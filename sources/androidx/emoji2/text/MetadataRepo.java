package androidx.emoji2.text;

import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.collection.ArrayMap;
import androidx.compose.animation.AndroidFlingSpline;
import androidx.compose.animation.FlingCalculator;
import androidx.compose.animation.core.AnimationVector;
import androidx.compose.animation.core.Animations;
import androidx.compose.animation.core.FloatAnimationSpec;
import androidx.compose.animation.core.VectorizedFiniteAnimationSpec;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.node.NodeChain;
import androidx.emoji2.text.MetadataRepo;
import androidx.emoji2.text.flatbuffer.MetadataItem;
import androidx.emoji2.text.flatbuffer.MetadataList;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManagerViewModel;
import androidx.fragment.app.FragmentStateManager;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Player;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.pgs.PgsParser$CueBuilder;
import androidx.media3.session.ConnectedControllersManager$$ExternalSyntheticLambda2;
import androidx.media3.session.ConnectedControllersManager$AsyncCommand;
import androidx.media3.session.ConnectedControllersManager$ConnectedControllerRecord;
import androidx.media3.session.MediaLibrarySessionImpl;
import androidx.media3.session.MediaSession$ControllerInfo;
import androidx.media3.session.MediaSessionImpl$$ExternalSyntheticLambda5;
import androidx.media3.session.SessionCommand;
import androidx.media3.session.SessionCommands;
import coil.util.Collections;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableList;
import com.google.common.util.concurrent.ImmediateFuture;
import com.google.common.util.concurrent.ListenableFuture;
import com.sonora.player.drive.DriveAPI;
import com.sonora.player.drive.DriveError;
import com.sonora.player.library.MediaLibrary$$ExternalSyntheticLambda5;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgressionIterator;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.connection.RealCall;
import okio.BufferedSource;

/* loaded from: classes.dex */
public final class MetadataRepo implements VectorizedFiniteAnimationSpec, SubtitleParser, Callback {
    public Object mEmojiCharArray;
    public final Object mMetadataList;
    public Object mRootNode;
    public Object mTypeface;

    public final class Node {
        public final SparseArray mChildren;
        public TypefaceEmojiRasterizer mData;

        public Node(int i) {
            this.mChildren = new SparseArray(i);
        }

        public final void put(TypefaceEmojiRasterizer typefaceEmojiRasterizer, int i, int i2) {
            int codepointAt = typefaceEmojiRasterizer.getCodepointAt(i);
            SparseArray sparseArray = this.mChildren;
            Node node = sparseArray == null ? null : (Node) sparseArray.get(codepointAt);
            if (node == null) {
                node = new Node(1);
                sparseArray.put(typefaceEmojiRasterizer.getCodepointAt(i), node);
            }
            if (i2 > i) {
                node.put(typefaceEmojiRasterizer, i + 1, i2);
            } else {
                node.mData = typefaceEmojiRasterizer;
            }
        }
    }

    public /* synthetic */ MetadataRepo(Object obj) {
        this.mMetadataList = obj;
    }

    public void addController(Object obj, MediaSession$ControllerInfo mediaSession$ControllerInfo, SessionCommands sessionCommands, Player.Commands commands) {
        synchronized (this.mMetadataList) {
            try {
                MediaSession$ControllerInfo controller = getController(obj);
                if (controller == null) {
                    ((ArrayMap) this.mEmojiCharArray).put(obj, mediaSession$ControllerInfo);
                    ((ArrayMap) this.mRootNode).put(mediaSession$ControllerInfo, new ConnectedControllersManager$ConnectedControllerRecord(obj, new NodeChain.Differ(), sessionCommands, commands));
                } else {
                    ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) this.mRootNode).get(controller);
                    Log.checkStateNotNull(connectedControllersManager$ConnectedControllerRecord);
                    connectedControllersManager$ConnectedControllerRecord.sessionCommands = sessionCommands;
                    connectedControllersManager$ConnectedControllerRecord.playerCommands = commands;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addFragment(Fragment fragment) {
        if (((ArrayList) this.mMetadataList).contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (((ArrayList) this.mMetadataList)) {
            ((ArrayList) this.mMetadataList).add(fragment);
        }
        fragment.mAdded = true;
    }

    public void addToCommandQueue(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i, ConnectedControllersManager$AsyncCommand connectedControllersManager$AsyncCommand) {
        synchronized (this.mMetadataList) {
            try {
                ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) this.mRootNode).get(mediaSession$ControllerInfo);
                if (connectedControllersManager$ConnectedControllerRecord != null) {
                    Player.Commands commands = connectedControllersManager$ConnectedControllerRecord.commandQueuePlayerCommands;
                    commands.getClass();
                    FlagSet.Builder builder = new FlagSet.Builder();
                    builder.addAll(commands.flags);
                    builder.add(i);
                    connectedControllersManager$ConnectedControllerRecord.commandQueuePlayerCommands = new Player.Commands(builder.build());
                    connectedControllersManager$ConnectedControllerRecord.commandQueue.add(connectedControllersManager$AsyncCommand);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Fragment findActiveFragment(String str) {
        FragmentStateManager fragmentStateManager = (FragmentStateManager) ((HashMap) this.mEmojiCharArray).get(str);
        if (fragmentStateManager != null) {
            return fragmentStateManager.mFragment;
        }
        return null;
    }

    public Fragment findFragmentByWho(String str) {
        for (FragmentStateManager fragmentStateManager : ((HashMap) this.mEmojiCharArray).values()) {
            if (fragmentStateManager != null) {
                Fragment fragment = fragmentStateManager.mFragment;
                if (!str.equals(fragment.mWho)) {
                    fragment = fragment.mChildFragmentManager.mFragmentStore.findFragmentByWho(str);
                }
                if (fragment != null) {
                    return fragment;
                }
            }
        }
        return null;
    }

    public void flushCommandQueue(final MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        synchronized (this.mMetadataList) {
            try {
                ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) this.mRootNode).get(mediaSession$ControllerInfo);
                if (connectedControllersManager$ConnectedControllerRecord == null) {
                    return;
                }
                final Player.Commands commands = connectedControllersManager$ConnectedControllerRecord.commandQueuePlayerCommands;
                connectedControllersManager$ConnectedControllerRecord.commandQueuePlayerCommands = Player.Commands.EMPTY;
                connectedControllersManager$ConnectedControllerRecord.commandQueue.add(new ConnectedControllersManager$AsyncCommand(mediaSession$ControllerInfo, commands) { // from class: androidx.media3.session.ConnectedControllersManager$$ExternalSyntheticLambda1
                    public final /* synthetic */ MediaSession$ControllerInfo f$1;

                    @Override // androidx.media3.session.ConnectedControllersManager$AsyncCommand
                    public final ListenableFuture run() {
                        MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) ((WeakReference) MetadataRepo.this.mTypeface).get();
                        if (mediaLibrarySessionImpl != null) {
                            mediaLibrarySessionImpl.onPlayerInteractionFinishedOnHandler(this.f$1);
                        }
                        return ImmediateFuture.NULL;
                    }
                });
                if (connectedControllersManager$ConnectedControllerRecord.commandQueueIsFlushing) {
                    return;
                }
                connectedControllersManager$ConnectedControllerRecord.commandQueueIsFlushing = true;
                flushCommandQueue(connectedControllersManager$ConnectedControllerRecord);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ArrayList getActiveFragmentStateManagers() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : ((HashMap) this.mEmojiCharArray).values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager);
            }
        }
        return arrayList;
    }

    public ArrayList getActiveFragments() {
        ArrayList arrayList = new ArrayList();
        for (FragmentStateManager fragmentStateManager : ((HashMap) this.mEmojiCharArray).values()) {
            if (fragmentStateManager != null) {
                arrayList.add(fragmentStateManager.mFragment);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public Player.Commands getAvailablePlayerCommands(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        synchronized (this.mMetadataList) {
            try {
                ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) this.mRootNode).get(mediaSession$ControllerInfo);
                if (connectedControllersManager$ConnectedControllerRecord == null) {
                    return null;
                }
                return connectedControllersManager$ConnectedControllerRecord.playerCommands;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ImmutableList getConnectedControllers() {
        ImmutableList copyOf;
        synchronized (this.mMetadataList) {
            copyOf = ImmutableList.copyOf(((ArrayMap) this.mEmojiCharArray).values());
        }
        return copyOf;
    }

    public MediaSession$ControllerInfo getController(Object obj) {
        MediaSession$ControllerInfo mediaSession$ControllerInfo;
        synchronized (this.mMetadataList) {
            mediaSession$ControllerInfo = (MediaSession$ControllerInfo) ((ArrayMap) this.mEmojiCharArray).get(obj);
        }
        return mediaSession$ControllerInfo;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 2;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        IntProgressionIterator it = Collections.until(0, animationVector.getSize$animation_core_release()).iterator();
        long j = 0;
        while (it.hasNext) {
            int nextInt = it.nextInt();
            j = Math.max(j, ((Animations) this.mMetadataList).get(nextInt).getDurationNanos(animationVector.get$animation_core_release(nextInt), animationVector2.get$animation_core_release(nextInt), animationVector3.get$animation_core_release(nextInt)));
        }
        return j;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getEndVelocity(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        if (((AnimationVector) this.mTypeface) == null) {
            this.mTypeface = animationVector3.newVector$animation_core_release();
        }
        AnimationVector animationVector4 = (AnimationVector) this.mTypeface;
        if (animationVector4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
            throw null;
        }
        int size$animation_core_release = animationVector4.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector5 = (AnimationVector) this.mTypeface;
            if (animationVector5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
                throw null;
            }
            animationVector5.set$animation_core_release(((Animations) this.mMetadataList).get(i).getEndVelocity(animationVector.get$animation_core_release(i), animationVector2.get$animation_core_release(i), animationVector3.get$animation_core_release(i)), i);
        }
        AnimationVector animationVector6 = (AnimationVector) this.mTypeface;
        if (animationVector6 != null) {
            return animationVector6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("endVelocityVector");
        throw null;
    }

    public List getFragments() {
        ArrayList arrayList;
        if (((ArrayList) this.mMetadataList).isEmpty()) {
            return java.util.Collections.emptyList();
        }
        synchronized (((ArrayList) this.mMetadataList)) {
            arrayList = new ArrayList((ArrayList) this.mMetadataList);
        }
        return arrayList;
    }

    public NodeChain.Differ getSequencedFutureManager(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord;
        synchronized (this.mMetadataList) {
            connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) this.mRootNode).get(mediaSession$ControllerInfo);
        }
        if (connectedControllersManager$ConnectedControllerRecord != null) {
            return connectedControllersManager$ConnectedControllerRecord.sequencedFutureManager;
        }
        return null;
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        if (((AnimationVector) this.mEmojiCharArray) == null) {
            this.mEmojiCharArray = animationVector.newVector$animation_core_release();
        }
        AnimationVector animationVector4 = (AnimationVector) this.mEmojiCharArray;
        if (animationVector4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("valueVector");
            throw null;
        }
        int size$animation_core_release = animationVector4.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector5 = (AnimationVector) this.mEmojiCharArray;
            if (animationVector5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("valueVector");
                throw null;
            }
            animationVector5.set$animation_core_release(((Animations) this.mMetadataList).get(i).getValueFromNanos(j, animationVector.get$animation_core_release(i), animationVector2.get$animation_core_release(i), animationVector3.get$animation_core_release(i)), i);
        }
        AnimationVector animationVector6 = (AnimationVector) this.mEmojiCharArray;
        if (animationVector6 != null) {
            return animationVector6;
        }
        Intrinsics.throwUninitializedPropertyAccessException("valueVector");
        throw null;
    }

    public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2) {
        if (((AnimationVector) this.mRootNode) == null) {
            this.mRootNode = animationVector.newVector$animation_core_release();
        }
        AnimationVector animationVector3 = (AnimationVector) this.mRootNode;
        if (animationVector3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            throw null;
        }
        int size$animation_core_release = animationVector3.getSize$animation_core_release();
        for (int i = 0; i < size$animation_core_release; i++) {
            AnimationVector animationVector4 = (AnimationVector) this.mRootNode;
            if (animationVector4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                throw null;
            }
            animationVector.getClass();
            long j2 = j / 1000000;
            FlingCalculator.FlingInfo flingInfo = ((FlingCalculator) ((DrawResult) this.mMetadataList).block).flingInfo(animationVector2.get$animation_core_release(i));
            long j3 = flingInfo.duration;
            animationVector4.set$animation_core_release((((Math.signum(flingInfo.initialVelocity) * AndroidFlingSpline.flingPosition(j3 > 0 ? j2 / j3 : 1.0f).velocityCoefficient) * flingInfo.distance) / j3) * 1000.0f, i);
        }
        AnimationVector animationVector5 = (AnimationVector) this.mRootNode;
        if (animationVector5 != null) {
            return animationVector5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        throw null;
    }

    public boolean isConnected(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        boolean z;
        synchronized (this.mMetadataList) {
            z = ((ArrayMap) this.mRootNode).get(mediaSession$ControllerInfo) != null;
        }
        return z;
    }

    public boolean isPlayerCommandAvailable(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord;
        synchronized (this.mMetadataList) {
            connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) this.mRootNode).get(mediaSession$ControllerInfo);
        }
        MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) ((WeakReference) this.mTypeface).get();
        return connectedControllersManager$ConnectedControllerRecord != null && connectedControllersManager$ConnectedControllerRecord.playerCommands.contains(i) && mediaLibrarySessionImpl != null && mediaLibrarySessionImpl.playerWrapper.getAvailableCommands().contains(i);
    }

    public boolean isSessionCommandAvailable(MediaSession$ControllerInfo mediaSession$ControllerInfo, SessionCommand sessionCommand) {
        ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord;
        synchronized (this.mMetadataList) {
            connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) this.mRootNode).get(mediaSession$ControllerInfo);
        }
        if (connectedControllersManager$ConnectedControllerRecord != null) {
            SessionCommands sessionCommands = connectedControllersManager$ConnectedControllerRecord.sessionCommands;
            sessionCommands.getClass();
            sessionCommand.getClass();
            if (sessionCommands.commands.contains(sessionCommand)) {
                return true;
            }
        }
        return false;
    }

    public void makeActive(FragmentStateManager fragmentStateManager) {
        Fragment fragment = fragmentStateManager.mFragment;
        String str = fragment.mWho;
        HashMap hashMap = (HashMap) this.mEmojiCharArray;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(fragment.mWho, fragmentStateManager);
        if (android.util.Log.isLoggable("FragmentManager", 2)) {
            android.util.Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public void makeInactive(FragmentStateManager fragmentStateManager) {
        Fragment fragment = fragmentStateManager.mFragment;
        if (fragment.mRetainInstance) {
            ((FragmentManagerViewModel) this.mTypeface).removeRetainedFragment(fragment);
        }
        if (((FragmentStateManager) ((HashMap) this.mEmojiCharArray).put(fragment.mWho, null)) != null && android.util.Log.isLoggable("FragmentManager", 2)) {
            android.util.Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    @Override // okhttp3.Callback
    public void onFailure(RealCall call, IOException iOException) {
        Intrinsics.checkNotNullParameter(call, "call");
        boolean z = call.canceled;
        CancellableContinuationImpl cancellableContinuationImpl = (CancellableContinuationImpl) this.mMetadataList;
        if (z) {
            cancellableContinuationImpl.cancel(null);
        } else {
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(iOException));
        }
    }

    @Override // okhttp3.Callback
    public void onResponse(RealCall call, Response response) {
        Object createFailure;
        byte[] bArr;
        BufferedSource source;
        Intrinsics.checkNotNullParameter(call, "call");
        DriveAPI driveAPI = (DriveAPI) this.mRootNode;
        File file = (File) this.mEmojiCharArray;
        Function1 function1 = (Function1) this.mTypeface;
        try {
            try {
                ResponseBody responseBody = response.body;
                int i = response.code;
                if (!(200 <= i && i < 300)) {
                    if (responseBody == null || (source = responseBody.source()) == null) {
                        bArr = new byte[0];
                    } else {
                        source.request(65536L);
                        bArr = source.getBuffer().readByteArray(Math.min(source.getBuffer().size, 65536L));
                    }
                    createFailure = new DriveAPI.DownloadAnswer(response.code, bArr);
                } else {
                    if (responseBody == null) {
                        throw DriveError.BadResponse.INSTANCE;
                    }
                    DriveAPI.access$writeBody(driveAPI, responseBody.source().inputStream(), file, function1);
                    createFailure = new DriveAPI.DownloadAnswer(response.code, new byte[0]);
                }
                CloseableKt.closeFinally(response, null);
            } finally {
            }
        } catch (Throwable th) {
            createFailure = ResultKt.createFailure(th);
        }
        if (call.canceled) {
            ((File) this.mEmojiCharArray).delete();
        }
        CancellableContinuationImpl cancellableContinuationImpl = (CancellableContinuationImpl) this.mMetadataList;
        Throwable m708exceptionOrNullimpl = Result.m708exceptionOrNullimpl(createFailure);
        if (m708exceptionOrNullimpl == null) {
            cancellableContinuationImpl.resumeWith((DriveAPI.DownloadAnswer) createFailure);
        } else if (call.canceled) {
            cancellableContinuationImpl.cancel(null);
        } else {
            cancellableContinuationImpl.resumeWith(ResultKt.createFailure(m708exceptionOrNullimpl));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        r9.setLimit(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007e, code lost:
    
        r1.reset();
        r6.reset(r9.limit, r9.data);
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce  */
    @Override // androidx.media3.extractor.text.SubtitleParser
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void parse(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        char c;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int readUnsignedInt24;
        Inflater inflater;
        int i8 = 4;
        int i9 = 128;
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.mMetadataList;
        parsableByteArray.reset(i + i2, bArr);
        parsableByteArray.setPosition(i);
        char c2 = 255;
        int i10 = 0;
        int i11 = 2;
        if (parsableByteArray.bytesLeft() > 0 && (parsableByteArray.data[parsableByteArray.position] & 255) == 120) {
            if (((Inflater) this.mTypeface) == null) {
                this.mTypeface = new Inflater();
            }
            inflater = (Inflater) this.mTypeface;
            int i12 = Util.SDK_INT;
            if (parsableByteArray.bytesLeft() > 0) {
                ParsableByteArray parsableByteArray2 = (ParsableByteArray) this.mEmojiCharArray;
                if (parsableByteArray2.data.length < parsableByteArray.bytesLeft()) {
                    parsableByteArray2.ensureCapacity(parsableByteArray.bytesLeft() * 2);
                }
                if (inflater == null) {
                    inflater = new Inflater();
                }
                inflater.setInput(parsableByteArray.data, parsableByteArray.position, parsableByteArray.bytesLeft());
                int i13 = 0;
                while (true) {
                    try {
                        byte[] bArr2 = parsableByteArray2.data;
                        i13 += inflater.inflate(bArr2, i13, bArr2.length - i13);
                        if (!inflater.finished()) {
                            if (inflater.needsDictionary() || inflater.needsInput()) {
                                break;
                            }
                            byte[] bArr3 = parsableByteArray2.data;
                            if (i13 == bArr3.length) {
                                parsableByteArray2.ensureCapacity(bArr3.length * 2);
                            }
                        } else {
                            break;
                        }
                    } catch (DataFormatException unused) {
                    } catch (Throwable th) {
                        inflater.reset();
                        throw th;
                    }
                }
            }
        }
        PgsParser$CueBuilder pgsParser$CueBuilder = (PgsParser$CueBuilder) this.mRootNode;
        pgsParser$CueBuilder.planeWidth = 0;
        pgsParser$CueBuilder.planeHeight = 0;
        pgsParser$CueBuilder.bitmapX = 0;
        pgsParser$CueBuilder.bitmapY = 0;
        pgsParser$CueBuilder.bitmapWidth = 0;
        pgsParser$CueBuilder.bitmapHeight = 0;
        ParsableByteArray parsableByteArray3 = pgsParser$CueBuilder.bitmapData;
        parsableByteArray3.reset(0);
        pgsParser$CueBuilder.colorsSet = false;
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.bytesLeft() >= 3) {
            int i14 = parsableByteArray.limit;
            int readUnsignedByte = parsableByteArray.readUnsignedByte();
            int readUnsignedShort = parsableByteArray.readUnsignedShort();
            int i15 = parsableByteArray.position + readUnsignedShort;
            Cue cue = null;
            if (i15 > i14) {
                parsableByteArray.setPosition(i14);
                i3 = i9;
                c = c2;
                i4 = i10;
            } else {
                int[] iArr = pgsParser$CueBuilder.colors;
                if (readUnsignedByte != i9) {
                    switch (readUnsignedByte) {
                        case 20:
                            if (readUnsignedShort % 5 == i11) {
                                parsableByteArray.skipBytes(i11);
                                Arrays.fill(iArr, i10);
                                int i16 = readUnsignedShort / 5;
                                int i17 = i10;
                                while (i17 < i16) {
                                    int readUnsignedByte2 = parsableByteArray.readUnsignedByte();
                                    int[] iArr2 = iArr;
                                    double readUnsignedByte3 = parsableByteArray.readUnsignedByte();
                                    double readUnsignedByte4 = parsableByteArray.readUnsignedByte() - 128;
                                    double readUnsignedByte5 = parsableByteArray.readUnsignedByte() - 128;
                                    iArr2[readUnsignedByte2] = Util.constrainValue((int) ((readUnsignedByte5 * 1.772d) + readUnsignedByte3), 0, 255) | (parsableByteArray.readUnsignedByte() << 24) | (Util.constrainValue((int) ((1.402d * readUnsignedByte4) + readUnsignedByte3), 0, 255) << 16) | (Util.constrainValue((int) ((readUnsignedByte3 - (0.34414d * readUnsignedByte5)) - (readUnsignedByte4 * 0.71414d)), 0, 255) << 8);
                                    i17++;
                                    iArr = iArr2;
                                    i15 = i15;
                                    i16 = i16;
                                    c2 = 255;
                                }
                                c = c2;
                                i7 = i15;
                                pgsParser$CueBuilder.colorsSet = true;
                                break;
                            }
                            c = c2;
                            i7 = i15;
                            break;
                        case 21:
                            if (readUnsignedShort >= i8) {
                                parsableByteArray.skipBytes(3);
                                int i18 = readUnsignedShort - 4;
                                if (((parsableByteArray.readUnsignedByte() & i9) != 0 ? 1 : i10) != 0) {
                                    if (i18 >= 7 && (readUnsignedInt24 = parsableByteArray.readUnsignedInt24()) >= i8) {
                                        pgsParser$CueBuilder.bitmapWidth = parsableByteArray.readUnsignedShort();
                                        pgsParser$CueBuilder.bitmapHeight = parsableByteArray.readUnsignedShort();
                                        parsableByteArray3.reset(readUnsignedInt24 - i8);
                                        i18 = readUnsignedShort - 11;
                                    }
                                }
                                int i19 = parsableByteArray3.position;
                                int i20 = parsableByteArray3.limit;
                                if (i19 < i20 && i18 > 0) {
                                    int min = Math.min(i18, i20 - i19);
                                    parsableByteArray.readBytes(parsableByteArray3.data, i19, min);
                                    parsableByteArray3.setPosition(i19 + min);
                                }
                            }
                            c = c2;
                            i7 = i15;
                            break;
                        case 22:
                            if (readUnsignedShort >= 19) {
                                pgsParser$CueBuilder.planeWidth = parsableByteArray.readUnsignedShort();
                                pgsParser$CueBuilder.planeHeight = parsableByteArray.readUnsignedShort();
                                parsableByteArray.skipBytes(11);
                                pgsParser$CueBuilder.bitmapX = parsableByteArray.readUnsignedShort();
                                pgsParser$CueBuilder.bitmapY = parsableByteArray.readUnsignedShort();
                            }
                            c = c2;
                            i7 = i15;
                            break;
                        default:
                            c = c2;
                            i7 = i15;
                            break;
                    }
                    i5 = i7;
                    i4 = 0;
                    i3 = 128;
                } else {
                    c = c2;
                    if (pgsParser$CueBuilder.planeWidth == 0 || pgsParser$CueBuilder.planeHeight == 0 || pgsParser$CueBuilder.bitmapWidth == 0 || pgsParser$CueBuilder.bitmapHeight == 0 || (i6 = parsableByteArray3.limit) == 0 || parsableByteArray3.position != i6 || !pgsParser$CueBuilder.colorsSet) {
                        i3 = 128;
                    } else {
                        parsableByteArray3.setPosition(0);
                        int i21 = pgsParser$CueBuilder.bitmapWidth * pgsParser$CueBuilder.bitmapHeight;
                        int[] iArr3 = new int[i21];
                        int i22 = 0;
                        while (i22 < i21) {
                            int readUnsignedByte6 = parsableByteArray3.readUnsignedByte();
                            if (readUnsignedByte6 != 0) {
                                iArr3[i22] = iArr[readUnsignedByte6];
                                i22++;
                            } else {
                                int readUnsignedByte7 = parsableByteArray3.readUnsignedByte();
                                if (readUnsignedByte7 != 0) {
                                    int readUnsignedByte8 = ((readUnsignedByte7 & 64) == 0 ? readUnsignedByte7 & 63 : ((readUnsignedByte7 & 63) << 8) | parsableByteArray3.readUnsignedByte()) + i22;
                                    Arrays.fill(iArr3, i22, readUnsignedByte8, (readUnsignedByte7 & 128) == 0 ? iArr[0] : iArr[parsableByteArray3.readUnsignedByte()]);
                                    i22 = readUnsignedByte8;
                                }
                            }
                        }
                        i3 = 128;
                        Bitmap createBitmap = Bitmap.createBitmap(iArr3, pgsParser$CueBuilder.bitmapWidth, pgsParser$CueBuilder.bitmapHeight, Bitmap.Config.ARGB_8888);
                        float f = pgsParser$CueBuilder.bitmapX;
                        float f2 = pgsParser$CueBuilder.planeWidth;
                        float f3 = f / f2;
                        float f4 = pgsParser$CueBuilder.bitmapY;
                        float f5 = pgsParser$CueBuilder.planeHeight;
                        cue = new Cue(null, null, null, createBitmap, f4 / f5, 0, 0, f3, 0, Integer.MIN_VALUE, -3.4028235E38f, pgsParser$CueBuilder.bitmapWidth / f2, pgsParser$CueBuilder.bitmapHeight / f5, false, -16777216, Integer.MIN_VALUE, 0.0f);
                    }
                    i4 = 0;
                    pgsParser$CueBuilder.planeWidth = 0;
                    pgsParser$CueBuilder.planeHeight = 0;
                    pgsParser$CueBuilder.bitmapX = 0;
                    pgsParser$CueBuilder.bitmapY = 0;
                    pgsParser$CueBuilder.bitmapWidth = 0;
                    pgsParser$CueBuilder.bitmapHeight = 0;
                    parsableByteArray3.reset(0);
                    pgsParser$CueBuilder.colorsSet = false;
                    i5 = i15;
                }
                parsableByteArray.setPosition(i5);
            }
            if (cue != null) {
                arrayList.add(cue);
            }
            i10 = i4;
            c2 = c;
            i9 = i3;
            i8 = 4;
            i11 = 2;
        }
        consumer.accept(new CuesWithTiming(arrayList, -9223372036854775807L, -9223372036854775807L));
        inflater.reset();
        PgsParser$CueBuilder pgsParser$CueBuilder2 = (PgsParser$CueBuilder) this.mRootNode;
        pgsParser$CueBuilder2.planeWidth = 0;
        pgsParser$CueBuilder2.planeHeight = 0;
        pgsParser$CueBuilder2.bitmapX = 0;
        pgsParser$CueBuilder2.bitmapY = 0;
        pgsParser$CueBuilder2.bitmapWidth = 0;
        pgsParser$CueBuilder2.bitmapHeight = 0;
        ParsableByteArray parsableByteArray32 = pgsParser$CueBuilder2.bitmapData;
        parsableByteArray32.reset(0);
        pgsParser$CueBuilder2.colorsSet = false;
        ArrayList arrayList2 = new ArrayList();
        while (parsableByteArray.bytesLeft() >= 3) {
        }
        consumer.accept(new CuesWithTiming(arrayList2, -9223372036854775807L, -9223372036854775807L));
    }

    public void removeController(MediaSession$ControllerInfo mediaSession$ControllerInfo) {
        synchronized (this.mMetadataList) {
            try {
                ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) this.mRootNode).remove(mediaSession$ControllerInfo);
                if (connectedControllersManager$ConnectedControllerRecord == null) {
                    return;
                }
                ((ArrayMap) this.mEmojiCharArray).remove(connectedControllersManager$ConnectedControllerRecord.controllerKey);
                connectedControllersManager$ConnectedControllerRecord.sequencedFutureManager.release();
                MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) ((WeakReference) this.mTypeface).get();
                if (mediaLibrarySessionImpl == null || mediaLibrarySessionImpl.isReleased()) {
                    return;
                }
                Util.postOrRun(mediaLibrarySessionImpl.applicationHandler, new MediaSessionImpl$$ExternalSyntheticLambda5(mediaLibrarySessionImpl, mediaSession$ControllerInfo, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public MetadataRepo(int i) {
        switch (i) {
            case OffsetKt.End /* 6 */:
                this.mMetadataList = new ParsableByteArray();
                this.mEmojiCharArray = new ParsableByteArray();
                this.mRootNode = new PgsParser$CueBuilder();
                break;
            default:
                this.mMetadataList = new ArrayList();
                this.mEmojiCharArray = new HashMap();
                this.mRootNode = new HashMap();
                break;
        }
    }

    public boolean isSessionCommandAvailable(MediaSession$ControllerInfo mediaSession$ControllerInfo, int i) {
        ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord;
        synchronized (this.mMetadataList) {
            connectedControllersManager$ConnectedControllerRecord = (ConnectedControllersManager$ConnectedControllerRecord) ((ArrayMap) this.mRootNode).get(mediaSession$ControllerInfo);
        }
        if (connectedControllersManager$ConnectedControllerRecord == null) {
            return false;
        }
        SessionCommands sessionCommands = connectedControllersManager$ConnectedControllerRecord.sessionCommands;
        sessionCommands.getClass();
        Log.checkArgument("Use contains(Command) for custom command", i != 0);
        Iterator<E> it = sessionCommands.commands.iterator();
        while (it.hasNext()) {
            if (((SessionCommand) it.next()).commandCode == i) {
                return true;
            }
        }
        return false;
    }

    public MetadataRepo(MediaLibrarySessionImpl mediaLibrarySessionImpl) {
        this.mEmojiCharArray = new ArrayMap(0);
        this.mRootNode = new ArrayMap(0);
        this.mMetadataList = new Object();
        this.mTypeface = new WeakReference(mediaLibrarySessionImpl);
    }

    public void flushCommandQueue(ConnectedControllersManager$ConnectedControllerRecord connectedControllersManager$ConnectedControllerRecord) {
        MediaLibrarySessionImpl mediaLibrarySessionImpl = (MediaLibrarySessionImpl) ((WeakReference) this.mTypeface).get();
        if (mediaLibrarySessionImpl == null) {
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        while (atomicBoolean.get()) {
            atomicBoolean.set(false);
            ConnectedControllersManager$AsyncCommand connectedControllersManager$AsyncCommand = (ConnectedControllersManager$AsyncCommand) connectedControllersManager$ConnectedControllerRecord.commandQueue.poll();
            if (connectedControllersManager$AsyncCommand == null) {
                connectedControllersManager$ConnectedControllerRecord.commandQueueIsFlushing = false;
                return;
            }
            AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            Util.postOrRun(mediaLibrarySessionImpl.applicationHandler, new MediaLibrary$$ExternalSyntheticLambda5(mediaLibrarySessionImpl, getController(connectedControllersManager$ConnectedControllerRecord.controllerKey), new ConnectedControllersManager$$ExternalSyntheticLambda2(this, connectedControllersManager$AsyncCommand, atomicBoolean2, connectedControllersManager$ConnectedControllerRecord, atomicBoolean)));
            atomicBoolean2.set(false);
        }
    }

    public MetadataRepo(Typeface typeface, MetadataList metadataList) {
        int i;
        int i2;
        this.mTypeface = typeface;
        this.mMetadataList = metadataList;
        this.mRootNode = new Node(1024);
        int __offset = metadataList.__offset(6);
        if (__offset != 0) {
            int i3 = __offset + metadataList.bb_pos;
            i = ((ByteBuffer) metadataList.bb).getInt(((ByteBuffer) metadataList.bb).getInt(i3) + i3);
        } else {
            i = 0;
        }
        this.mEmojiCharArray = new char[i * 2];
        int __offset2 = metadataList.__offset(6);
        if (__offset2 != 0) {
            int i4 = __offset2 + metadataList.bb_pos;
            i2 = ((ByteBuffer) metadataList.bb).getInt(((ByteBuffer) metadataList.bb).getInt(i4) + i4);
        } else {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i2; i5++) {
            TypefaceEmojiRasterizer typefaceEmojiRasterizer = new TypefaceEmojiRasterizer(this, i5);
            MetadataItem metadataItem = typefaceEmojiRasterizer.getMetadataItem();
            int __offset3 = metadataItem.__offset(4);
            Character.toChars(__offset3 != 0 ? ((ByteBuffer) metadataItem.bb).getInt(__offset3 + metadataItem.bb_pos) : 0, (char[]) this.mEmojiCharArray, i5 * 2);
            if (typefaceEmojiRasterizer.getCodepointsLength() > 0) {
                ((Node) this.mRootNode).put(typefaceEmojiRasterizer, 0, typefaceEmojiRasterizer.getCodepointsLength() - 1);
            } else {
                throw new IllegalArgumentException("invalid metadata codepoint length");
            }
        }
    }

    @Override // androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        if (((AnimationVector) this.mRootNode) == null) {
            this.mRootNode = animationVector3.newVector$animation_core_release();
        }
        AnimationVector animationVector4 = (AnimationVector) this.mRootNode;
        if (animationVector4 != null) {
            int size$animation_core_release = animationVector4.getSize$animation_core_release();
            for (int i = 0; i < size$animation_core_release; i++) {
                AnimationVector animationVector5 = (AnimationVector) this.mRootNode;
                if (animationVector5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
                    throw null;
                }
                animationVector5.set$animation_core_release(((Animations) this.mMetadataList).get(i).getVelocityFromNanos(j, animationVector.get$animation_core_release(i), animationVector2.get$animation_core_release(i), animationVector3.get$animation_core_release(i)), i);
            }
            AnimationVector animationVector6 = (AnimationVector) this.mRootNode;
            if (animationVector6 != null) {
                return animationVector6;
            }
            Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("velocityVector");
        throw null;
    }

    public MetadataRepo(CancellableContinuationImpl cancellableContinuationImpl, File file, DriveAPI driveAPI, Function1 function1) {
        this.mMetadataList = cancellableContinuationImpl;
        this.mEmojiCharArray = file;
        this.mRootNode = driveAPI;
        this.mTypeface = function1;
    }

    public MetadataRepo(String artist, String title, String album, Double d) {
        Intrinsics.checkNotNullParameter(artist, "artist");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(album, "album");
        this.mMetadataList = artist;
        this.mEmojiCharArray = title;
        this.mRootNode = album;
        this.mTypeface = d;
    }

    public MetadataRepo(RegularImmutableList regularImmutableList, NalUnitUtil.H265RepFormatsAndIndices h265RepFormatsAndIndices, NalUnitUtil.H265RepFormatsAndIndices h265RepFormatsAndIndices2, NalUnitUtil.H265RepFormatsAndIndices h265RepFormatsAndIndices3) {
        Object obj;
        if (regularImmutableList != null) {
            obj = ImmutableList.copyOf((Collection) regularImmutableList);
        } else {
            ImmutableList.Itr itr = ImmutableList.EMPTY_ITR;
            obj = RegularImmutableList.EMPTY;
        }
        this.mMetadataList = obj;
        this.mEmojiCharArray = h265RepFormatsAndIndices;
        this.mRootNode = h265RepFormatsAndIndices2;
        this.mTypeface = h265RepFormatsAndIndices3;
    }

    public MetadataRepo(FloatAnimationSpec floatAnimationSpec) {
        this(new DrawResult(floatAnimationSpec));
    }

    public MetadataRepo(TrackGroupArray trackGroupArray, boolean[] zArr) {
        this.mMetadataList = trackGroupArray;
        this.mEmojiCharArray = zArr;
        int i = trackGroupArray.length;
        this.mRootNode = new boolean[i];
        this.mTypeface = new boolean[i];
    }
}
