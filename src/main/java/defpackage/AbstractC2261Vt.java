package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;

/* JADX INFO: renamed from: Vt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2261Vt {
    public static final MD a = new MD(-1, null, null, 0);
    public static final int b = AbstractC5957m73.d(32, 0, 0, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");
    public static final int c = AbstractC5957m73.d(ModuleDescriptor.MODULE_VERSION, 0, 0, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");
    public static final C2659Zo1 d = new C2659Zo1("BUFFERED", 7);
    public static final C2659Zo1 e = new C2659Zo1("SHOULD_BUFFER", 7);
    public static final C2659Zo1 f = new C2659Zo1("S_RESUMING_BY_RCV", 7);
    public static final C2659Zo1 g = new C2659Zo1("RESUMING_BY_EB", 7);
    public static final C2659Zo1 h = new C2659Zo1("POISONED", 7);
    public static final C2659Zo1 i = new C2659Zo1("DONE_RCV", 7);
    public static final C2659Zo1 j = new C2659Zo1("INTERRUPTED_SEND", 7);
    public static final C2659Zo1 k = new C2659Zo1("INTERRUPTED_RCV", 7);
    public static final C2659Zo1 l = new C2659Zo1("CHANNEL_CLOSED", 7);
    public static final C2659Zo1 m = new C2659Zo1("SUSPEND", 7);
    public static final C2659Zo1 n = new C2659Zo1("SUSPEND_NO_WAITER", 7);
    public static final C2659Zo1 o = new C2659Zo1("FAILED", 7);
    public static final C2659Zo1 p = new C2659Zo1("NO_RECEIVE_RESULT", 7);
    public static final C2659Zo1 q = new C2659Zo1("CLOSE_HANDLER_CLOSED", 7);
    public static final C2659Zo1 r = new C2659Zo1("CLOSE_HANDLER_INVOKED", 7);
    public static final C2659Zo1 s = new C2659Zo1("NO_CLOSE_CAUSE", 7);

    public static final boolean a(InterfaceC2077Tz interfaceC2077Tz, Object obj, InterfaceC0139Bi0 interfaceC0139Bi0) {
        C2659Zo1 c2659Zo1T = interfaceC2077Tz.t(obj, interfaceC0139Bi0);
        if (c2659Zo1T == null) {
            return false;
        }
        interfaceC2077Tz.J(c2659Zo1T);
        return true;
    }
}
