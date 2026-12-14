package defpackage;

import android.content.Context;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: En0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0471En0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ int T = 5;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0471En0(Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0471En0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0471En0(this.S, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C2640Zj2 c2640Zj2;
        Gg3.i(obj);
        C0457Ej2 c0457Ej2 = C0561Fj2.g;
        Context context = this.S;
        C0561Fj2 c0561Fj2G = c0457Ej2.g(context);
        if (c0561Fj2G == null) {
            return new C8545vn0(null, 0.0f, "Speaker model nahi mila.", null);
        }
        List list = AbstractC0575Fn0.a;
        float[] fArrA = AbstractC0575Fn0.a(context, this.T);
        if (fArrA == null) {
            return new C8545vn0(null, 0.0f, "Mic nahi mila — dobara try karo.", null);
        }
        float f = 0.0f;
        for (float f2 : fArrA) {
            float fAbs = Math.abs(f2);
            if (fAbs > f) {
                f = fAbs;
            }
        }
        if (f > 0.99f) {
            return new C8545vn0(null, 0.0f, "Awaaz bahut tez thi (clipping) — thoda door se bolo.", null);
        }
        C8128uE0 c8128uE0 = C2912ak2.d;
        C5911ly1 c5911ly1D = c8128uE0.k(context).d(fArrA);
        if (c5911ly1D == null) {
            c2640Zj2 = new C2640Zj2(0.0f, 0.0f, false);
        } else {
            boolean[] zArr = (boolean[]) c5911ly1D.O;
            boolean zBooleanValue = ((Boolean) c5911ly1D.P).booleanValue();
            int i = 0;
            for (boolean z : zArr) {
                if (z) {
                    i++;
                }
            }
            c2640Zj2 = new C2640Zj2((i * 512) / 16000.0f, i / zArr.length, zBooleanValue);
        }
        float f3 = c2640Zj2.a;
        if (f3 < 1.8f) {
            return new C8545vn0(null, f3, AbstractC6079mb1.e("Sirf ", String.format("%.1f", Arrays.copyOf(new Object[]{new Float(f3)}, 1)), "s bol paaye — poora vaakya bolo."), null);
        }
        float[] fArrB = c8128uE0.k(context).b(fArrA);
        if (fArrB.length != 0) {
            fArrA = fArrB;
        }
        float[] fArrE = c0561Fj2G.e(fArrA);
        return fArrE == null ? new C8545vn0(null, f3, "Voiceprint nahi ban paayi.", null) : new C8545vn0(fArrE, f3, null, fArrA);
    }
}
