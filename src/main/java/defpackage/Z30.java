package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z30 {
    public static final HashMap a;
    public static final HashMap b;
    public static final HashMap c;

    static {
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        b = map2;
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        c = map4;
        map.put(8, new HashSet(Collections.singletonList(8)));
        map.put(10, new HashSet(Collections.singletonList(10)));
        map.put(0, new HashSet(Arrays.asList(8, 10)));
        map2.put(0, new HashSet(Arrays.asList(0, 1, 2, 3, 4)));
        map2.put(1, new HashSet(Collections.singletonList(0)));
        map2.put(2, new HashSet(Arrays.asList(1, 2, 3, 4)));
        map2.put(3, new HashSet(Collections.singletonList(1)));
        map2.put(4, new HashSet(Collections.singletonList(2)));
        map2.put(5, new HashSet(Collections.singletonList(3)));
        map2.put(6, new HashSet(Collections.singletonList(4)));
        map3.put(0, 1);
        map3.put(1, 3);
        map3.put(2, 4);
        map3.put(3, 5);
        map3.put(4, 6);
        HashMap map5 = new HashMap();
        W30 w30 = W30.d;
        map5.put(w30, 1);
        W30 w31 = W30.e;
        map5.put(w31, 2);
        W30 w32 = W30.f;
        map5.put(w32, 4096);
        W30 w33 = W30.g;
        map5.put(w33, 8192);
        HashMap map6 = new HashMap();
        map6.put(w30, 1);
        map6.put(w31, 2);
        map6.put(w32, 4096);
        map6.put(w33, 8192);
        HashMap map7 = new HashMap();
        map7.put(w30, 1);
        map7.put(w31, 4);
        map7.put(w32, 4096);
        map7.put(w33, 16384);
        HashMap map8 = new HashMap();
        map8.put(W30.h, Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE));
        map8.put(W30.i, 512);
        map4.put("video/hevc", map5);
        map4.put("video/av01", map6);
        map4.put("video/x-vnd.on2.vp9", map7);
        map4.put("video/dolby-vision", map8);
    }
}
