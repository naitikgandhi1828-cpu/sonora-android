package kotlin.io;

import coil.network.HttpException;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt$filterNotNull$1;
import kotlin.sequences.TransformingSequence$iterator$1;
import kotlinx.coroutines.CoroutineContextKt$$ExternalSyntheticLambda0;

/* loaded from: classes.dex */
public final class FileTreeWalk implements Sequence {
    public final FileWalkDirection direction;
    public final int maxDepth;
    public final CoroutineContextKt$$ExternalSyntheticLambda0 onFail;
    public final File start;

    public abstract class DirectoryState extends WalkState {
    }

    public abstract class WalkState {
        public final File root;

        public WalkState(File root) {
            Intrinsics.checkNotNullParameter(root, "root");
            this.root = root;
        }

        public abstract File step();
    }

    public FileTreeWalk(File file, FileWalkDirection fileWalkDirection, CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0, int i) {
        this.start = file;
        this.direction = fileWalkDirection;
        this.onFail = coroutineContextKt$$ExternalSyntheticLambda0;
        this.maxDepth = i;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new FileTreeWalkIterator(this);
    }

    public final class FileTreeWalkIterator implements Iterator, KMappedMarker {
        public final /* synthetic */ int $r8$classId;
        public Object nextValue;
        public final Object state;
        public int state$1;
        public final /* synthetic */ Sequence this$0;

        public final class BottomUpDirectoryState extends DirectoryState {
            public boolean failed;
            public int fileIndex;
            public File[] fileList;
            public boolean rootVisited;
            public final /* synthetic */ FileTreeWalkIterator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BottomUpDirectoryState(FileTreeWalkIterator fileTreeWalkIterator, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.this$0 = fileTreeWalkIterator;
            }

            @Override // kotlin.io.FileTreeWalk.WalkState
            public final File step() {
                boolean z = this.failed;
                FileTreeWalkIterator fileTreeWalkIterator = this.this$0;
                File file = this.root;
                if (!z && this.fileList == null) {
                    ((FileTreeWalk) fileTreeWalkIterator.this$0).getClass();
                    File[] listFiles = file.listFiles();
                    this.fileList = listFiles;
                    if (listFiles == null) {
                        CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0 = ((FileTreeWalk) fileTreeWalkIterator.this$0).onFail;
                        if (coroutineContextKt$$ExternalSyntheticLambda0 != null) {
                            coroutineContextKt$$ExternalSyntheticLambda0.invoke(file, new NoSuchFileException(file));
                        }
                        this.failed = true;
                    }
                }
                File[] fileArr = this.fileList;
                if (fileArr != null && this.fileIndex < fileArr.length) {
                    Intrinsics.checkNotNull(fileArr);
                    int i = this.fileIndex;
                    this.fileIndex = i + 1;
                    return fileArr[i];
                }
                if (this.rootVisited) {
                    ((FileTreeWalk) fileTreeWalkIterator.this$0).getClass();
                    return null;
                }
                this.rootVisited = true;
                return file;
            }
        }

        public final class SingleFileState extends WalkState {
            public boolean visited;

            @Override // kotlin.io.FileTreeWalk.WalkState
            public final File step() {
                if (this.visited) {
                    return null;
                }
                this.visited = true;
                return this.root;
            }
        }

        public final class TopDownDirectoryState extends DirectoryState {
            public int fileIndex;
            public File[] fileList;
            public boolean rootVisited;
            public final /* synthetic */ FileTreeWalkIterator this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TopDownDirectoryState(FileTreeWalkIterator fileTreeWalkIterator, File rootDir) {
                super(rootDir);
                Intrinsics.checkNotNullParameter(rootDir, "rootDir");
                this.this$0 = fileTreeWalkIterator;
            }

            @Override // kotlin.io.FileTreeWalk.WalkState
            public final File step() {
                CoroutineContextKt$$ExternalSyntheticLambda0 coroutineContextKt$$ExternalSyntheticLambda0;
                boolean z = this.rootVisited;
                FileTreeWalkIterator fileTreeWalkIterator = this.this$0;
                File file = this.root;
                if (!z) {
                    ((FileTreeWalk) fileTreeWalkIterator.this$0).getClass();
                    this.rootVisited = true;
                    return file;
                }
                File[] fileArr = this.fileList;
                if (fileArr != null && this.fileIndex >= fileArr.length) {
                    ((FileTreeWalk) fileTreeWalkIterator.this$0).getClass();
                    return null;
                }
                if (fileArr == null) {
                    File[] listFiles = file.listFiles();
                    this.fileList = listFiles;
                    if (listFiles == null && (coroutineContextKt$$ExternalSyntheticLambda0 = ((FileTreeWalk) fileTreeWalkIterator.this$0).onFail) != null) {
                        coroutineContextKt$$ExternalSyntheticLambda0.invoke(file, new NoSuchFileException(file));
                    }
                    File[] fileArr2 = this.fileList;
                    if (fileArr2 == null || fileArr2.length == 0) {
                        ((FileTreeWalk) fileTreeWalkIterator.this$0).getClass();
                        return null;
                    }
                }
                File[] fileArr3 = this.fileList;
                Intrinsics.checkNotNull(fileArr3);
                int i = this.fileIndex;
                this.fileIndex = i + 1;
                return fileArr3[i];
            }
        }

        public FileTreeWalkIterator(FileTreeWalk fileTreeWalk) {
            this.$r8$classId = 0;
            this.this$0 = fileTreeWalk;
            ArrayDeque arrayDeque = new ArrayDeque();
            this.state = arrayDeque;
            if (fileTreeWalk.start.isDirectory()) {
                arrayDeque.push(directoryState(fileTreeWalk.start));
            } else {
                if (!fileTreeWalk.start.isFile()) {
                    this.state$1 = 2;
                    return;
                }
                File rootFile = fileTreeWalk.start;
                Intrinsics.checkNotNullParameter(rootFile, "rootFile");
                arrayDeque.push(new SingleFileState(rootFile));
            }
        }

        public void calcNext() {
            Object next;
            do {
                Iterator it = (Iterator) this.state;
                if (!it.hasNext()) {
                    this.state$1 = 0;
                    return;
                } else {
                    next = it.next();
                    ((LinesSequence) this.this$0).getClass();
                }
            } while (((Boolean) SequencesKt___SequencesKt$filterNotNull$1.INSTANCE.invoke(next)).booleanValue());
            this.nextValue = next;
            this.state$1 = 1;
        }

        public void computeNext() {
            File file;
            File step;
            while (true) {
                ArrayDeque arrayDeque = (ArrayDeque) this.state;
                WalkState walkState = (WalkState) arrayDeque.peek();
                if (walkState == null) {
                    file = null;
                    break;
                }
                step = walkState.step();
                if (step == null) {
                    arrayDeque.pop();
                } else if (step.equals(walkState.root) || !step.isDirectory() || arrayDeque.size() >= ((FileTreeWalk) this.this$0).maxDepth) {
                    break;
                } else {
                    arrayDeque.push(directoryState(step));
                }
            }
            file = step;
            if (file == null) {
                this.state$1 = 2;
            } else {
                this.nextValue = file;
                this.state$1 = 1;
            }
        }

        public DirectoryState directoryState(File file) {
            int ordinal = ((FileTreeWalk) this.this$0).direction.ordinal();
            if (ordinal == 0) {
                return new TopDownDirectoryState(this, file);
            }
            if (ordinal == 1) {
                return new BottomUpDirectoryState(this, file);
            }
            throw new HttpException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    int i = this.state$1;
                    if (i == 0) {
                        this.state$1 = 3;
                        computeNext();
                        if (this.state$1 != 1) {
                            return false;
                        }
                    } else if (i != 1) {
                        if (i == 2) {
                            return false;
                        }
                        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
                    }
                    return true;
                default:
                    if (this.state$1 == -1) {
                        calcNext();
                    }
                    return this.state$1 == 1;
            }
        }

        @Override // java.util.Iterator
        public final Object next() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    int i = this.state$1;
                    if (i == 1) {
                        this.state$1 = 0;
                        return this.nextValue;
                    }
                    if (i != 2) {
                        this.state$1 = 3;
                        computeNext();
                        if (this.state$1 == 1) {
                            this.state$1 = 0;
                            return this.nextValue;
                        }
                    }
                    throw new NoSuchElementException();
                default:
                    if (this.state$1 == -1) {
                        calcNext();
                    }
                    if (this.state$1 == 0) {
                        throw new NoSuchElementException();
                    }
                    Object obj = this.nextValue;
                    this.nextValue = null;
                    this.state$1 = -1;
                    return obj;
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            switch (this.$r8$classId) {
                case GooglePlayServicesUtil.$r8$clinit /* 0 */:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
                default:
                    throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            }
        }

        public FileTreeWalkIterator(LinesSequence linesSequence) {
            this.$r8$classId = 1;
            this.this$0 = linesSequence;
            this.state = new TransformingSequence$iterator$1((GeneratorSequence) linesSequence.reader);
            this.state$1 = -1;
        }
    }
}
