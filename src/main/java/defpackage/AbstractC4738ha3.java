package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.view.KeyEvent;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.List;

/* JADX INFO: renamed from: ha3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4738ha3 {
    public static final void a(Object obj, EnumC8377v92 enumC8377v92, long j, C7639sQ c7639sQ, int i) {
        Object obj2;
        c7639sQ.d0(654474001);
        c7639sQ.b0(-1089890568);
        Object objQ = c7639sQ.Q();
        if (objQ == C6300nQ.a) {
            c7639sQ.l0(obj);
            obj2 = obj;
        } else {
            obj2 = objQ;
        }
        c7639sQ.r(false);
        A03.e(c7639sQ, new C7457rj0(obj, obj2, enumC8377v92, j, null), obj);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C1665Qa(obj, enumC8377v92, j, i, 1);
        }
    }

    public static final void b(int i, C7639sQ c7639sQ, InterfaceC3170bi1 interfaceC3170bi1, boolean z) {
        InterfaceC3170bi1 interfaceC3170bi2;
        c7639sQ.d0(1866001716);
        int i2 = i | 6;
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC3170bi2 = interfaceC3170bi1;
        } else {
            interfaceC3170bi2 = C2527Yh1.b;
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            A03.e(c7639sQ, new C7725sj0(context, null), UG2.a);
            InterfaceC6123mk1 interfaceC6123mk1F = I2.f(C7190qj0.j, c7639sQ);
            String strI = AbstractC5952m63.i(c(interfaceC6123mk1F) ? R.string.toolsui_gamesfx_mute : R.string.toolsui_gamesfx_unmute, c7639sQ);
            c7639sQ.b0(-1240158823);
            if (z) {
                Bb3.e(new C7993tj0(0, interfaceC6123mk1F, context), AbstractC4532go0.g, d.l(interfaceC3170bi2, AbstractC0039Aj0.i), false, false, null, strI, null, ZF2.m(-1309354401, c7639sQ, new C8261uj0(interfaceC6123mk1F, 0)), c7639sQ, 100663344, 184);
                c7639sQ.r(false);
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new C8529vj0(interfaceC3170bi2, z, i, 0);
                    return;
                }
                return;
            }
            c7639sQ.r(false);
            Ze3.a(new C7993tj0(1, interfaceC6123mk1F, context), interfaceC3170bi2, false, null, null, ZF2.m(218854903, c7639sQ, new S8(12, strI, interfaceC6123mk1F)), c7639sQ, ((i2 << 3) & 112) | 196608, 28);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new C8529vj0(interfaceC3170bi2, z, i, 1);
        }
    }

    public static final boolean c(InterfaceC2232Vl2 interfaceC2232Vl2) {
        return ((Boolean) interfaceC2232Vl2.getValue()).booleanValue();
    }

    public static final void d(String str, List list, String str2, String str3, boolean z, boolean z2, long j, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1101208308);
        c7639sQ.b0(-1807461488);
        int i2 = (i & 14) ^ 6;
        boolean z3 = true;
        boolean z4 = (i2 > 4 && c7639sQ.g(str)) || (i & 6) == 4;
        Object objQ = c7639sQ.Q();
        Object obj = C6300nQ.a;
        if (z4 || objQ == obj) {
            objQ = R03.d(list.size());
            c7639sQ.l0(objQ);
        }
        c7639sQ.r(false);
        A03.f(str, Integer.valueOf(list.size()), new C8797wj0(null, (C8322uy1) objQ, str2, str3, list), c7639sQ);
        boolean z5 = z && z2;
        c7639sQ.b0(-1807449081);
        boolean z6 = (i2 > 4 && c7639sQ.g(str)) || (i & 6) == 4;
        Object objQ2 = c7639sQ.Q();
        if (z6 || objQ2 == obj) {
            objQ2 = T03.h(Boolean.valueOf(z5), H53.Y);
            c7639sQ.l0(objQ2);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
        c7639sQ.r(false);
        Boolean boolValueOf = Boolean.valueOf(z5);
        c7639sQ.b0(-1807446529);
        boolean zG = c7639sQ.g(interfaceC6123mk1) | c7639sQ.h(z5);
        if ((((i & 3670016) ^ 1572864) <= 1048576 || !c7639sQ.f(j)) && (i & 1572864) != 1048576) {
            z3 = false;
        }
        boolean z7 = z3 | zG;
        Object objQ3 = c7639sQ.Q();
        if (z7 || objQ3 == obj) {
            objQ3 = new C9065xj0(z5, j, interfaceC6123mk1, null);
            c7639sQ.l0(objQ3);
        }
        c7639sQ.r(false);
        A03.f(str, boolValueOf, (InterfaceC0555Fi0) objQ3, c7639sQ);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9333yj0(str, list, str2, str3, z, z2, j, i);
        }
    }

    public static final boolean e(int i, KeyEvent keyEvent) {
        return ((int) (AbstractC7864tF0.g(keyEvent) >> 32)) == i;
    }

    public static final void f(Matrix matrix, float[] fArr) {
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        float f10 = fArr[12];
        float f11 = fArr[13];
        float f12 = fArr[15];
        fArr[0] = f;
        fArr[1] = f5;
        fArr[2] = f10;
        fArr[3] = f2;
        fArr[4] = f6;
        fArr[5] = f11;
        fArr[6] = f4;
        fArr[7] = f8;
        fArr[8] = f12;
        matrix.setValues(fArr);
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        fArr[3] = f4;
        fArr[4] = f5;
        fArr[5] = f6;
        fArr[6] = f7;
        fArr[7] = f8;
        fArr[8] = f9;
    }

    public static final void g(Matrix matrix, float[] fArr) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        fArr[0] = f;
        fArr[1] = f4;
        fArr[2] = 0.0f;
        fArr[3] = f7;
        fArr[4] = f2;
        fArr[5] = f5;
        fArr[6] = 0.0f;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f3;
        fArr[13] = f6;
        fArr[14] = 0.0f;
        fArr[15] = f9;
    }
}
