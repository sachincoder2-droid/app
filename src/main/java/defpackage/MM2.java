package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class MM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ CG2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ C5412k6 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ boolean d0;
    public final /* synthetic */ WU e0;
    public final /* synthetic */ InterfaceC0035Ai0 f0;
    public final /* synthetic */ InterfaceC6123mk1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MM2(S72 s72, CG2 cg2, InterfaceC6123mk1 interfaceC6123mk1, Context context, C5412k6 c5412k6, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, boolean z, C3639dU c3639dU, C1833Rq c1833Rq, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = s72;
        this.V = cg2;
        this.W = interfaceC6123mk1;
        this.X = context;
        this.Y = c5412k6;
        this.Z = interfaceC6123mk2;
        this.a0 = interfaceC6123mk3;
        this.b0 = interfaceC6123mk4;
        this.c0 = interfaceC6123mk5;
        this.d0 = z;
        this.e0 = c3639dU;
        this.f0 = c1833Rq;
        this.g0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((MM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new MM2(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, (C3639dU) this.e0, (C1833Rq) this.f0, this.g0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        T7 t7;
        String str2;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = this.S;
                Gg3.i(obj);
            }
            str2 = str;
            t7 = (T7) obj;
            ArrayList arrayList = AbstractC6827pN2.a;
            this.b0.setValue(Boolean.FALSE);
            this.c0.setValue(t7);
            if (t7.a) {
                AbstractC6827pN2.h(this.d0, (C3639dU) this.e0, this.Z, this.a0, this.Y, this.X, this.W, (C1833Rq) this.f0, this.g0, str2);
            }
            return UG2.a;
        }
        Gg3.i(obj);
        this.T = 1;
        obj = AbstractC6827pN2.j(this, this.W, this.X);
        if (obj == xu) {
            return xu;
        }
        String str3 = (String) obj;
        if (AbstractC8011tn2.o(str3) && this.U.r()) {
            t7 = new T7(false, this.V.a(new Object[0], R.string.settings_voice_agentic_saved_key_shut));
            str2 = str3;
        } else {
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            LM2 lm2 = new LM2(str3, this.Y, this.Z, this.a0, null);
            this.S = str3;
            this.T = 2;
            Object objH = AbstractC5030if3.h(executorC8203uX, lm2, this);
            if (objH == xu) {
                return xu;
            }
            str = str3;
            obj = objH;
            str2 = str;
            t7 = (T7) obj;
        }
        ArrayList arrayList2 = AbstractC6827pN2.a;
        this.b0.setValue(Boolean.FALSE);
        this.c0.setValue(t7);
        if (t7.a) {
            AbstractC6827pN2.h(this.d0, (C3639dU) this.e0, this.Z, this.a0, this.Y, this.X, this.W, (C1833Rq) this.f0, this.g0, str2);
        }
        return UG2.a;
    }
}
