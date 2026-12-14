package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.Set;

/* JADX INFO: renamed from: Ot2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1536Ot2 {
    public static final Set a = B52.i(EnumC3746ds2.R, EnumC3746ds2.S, EnumC3746ds2.Q, EnumC3746ds2.T, EnumC3746ds2.U);

    public static final void a(AbstractC8575vu2 abstractC8575vu2, boolean z, C1121Kt2 c1121Kt2, C1121Kt2 c1121Kt3, C1017Jt2 c1017Jt2, C1017Jt2 c1017Jt3, C1224Lt2 c1224Lt2, C1017Jt2 c1017Jt4, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1342227608);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(abstractC8575vu2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(c1121Kt2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(c1121Kt3) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= c7639sQ.i(c1017Jt2) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= c7639sQ.i(c1017Jt3) ? 131072 : 65536;
        }
        if ((3670016 & i) == 0) {
            i2 |= c7639sQ.i(c1224Lt2) ? 1048576 : 524288;
        }
        if ((29360128 & i) == 0) {
            i2 |= c7639sQ.i(c1017Jt4) ? 8388608 : 4194304;
        }
        if ((i2 & 23967451) == 4793490 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(1542522466, c7639sQ, new C6778pB1(abstractC8575vu2, (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b), z, c1017Jt3, c1121Kt2, c1121Kt3, c1017Jt2, c1017Jt4, c1224Lt2)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C2105Ug(abstractC8575vu2, z, c1121Kt2, c1121Kt3, c1017Jt2, c1017Jt3, c1224Lt2, c1017Jt4, i);
        }
    }
}
