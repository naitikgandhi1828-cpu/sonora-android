package com.sonora.player.ui.browse;

import com.sonora.player.App;
import com.sonora.player.library.FolderNode;
import com.sonora.player.library.MediaLibrary;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyMap;

/* loaded from: classes.dex */
public abstract class FolderTrees {
    public static int generation = 0;
    public static Object index = EmptyMap.INSTANCE;
    public static FolderNode master = null;
    public static List roots = null;
    public static boolean scanning = false;
    public static int trackCount = -1;

    public static void refresh() {
        MediaLibrary library = App.getLibrary();
        List roots2 = library.getRoots();
        int size = library.tracks.size();
        boolean isScanning = library.isScanning();
        if (master != null && roots2 == roots && size == trackCount && isScanning == scanning) {
            return;
        }
        FolderNode folderTree = library.folderTree();
        HashMap hashMap = new HashMap();
        refresh$walk(hashMap, folderTree);
        roots = roots2;
        trackCount = size;
        scanning = isScanning;
        master = folderTree;
        index = hashMap;
        generation++;
    }

    public static final void refresh$walk(HashMap hashMap, FolderNode folderNode) {
        hashMap.put(folderNode.id, folderNode);
        Iterator it = folderNode.children.iterator();
        while (it.hasNext()) {
            refresh$walk(hashMap, (FolderNode) it.next());
        }
    }
}
