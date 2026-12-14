package defpackage;

import com.getmaya.android.R;
import java.util.Collections;

/* JADX INFO: renamed from: Wn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2344Wn2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ S72 T;
    public final /* synthetic */ CG2 U;
    public final /* synthetic */ C0265Cn2 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2344Wn2(S72 s72, CG2 cg2, C0265Cn2 c0265Cn2, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = s72;
        this.U = cg2;
        this.V = c0265Cn2;
        this.W = str;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
        this.Z = interfaceC6123mk3;
        this.a0 = interfaceC6123mk4;
        this.b0 = interfaceC6123mk5;
        this.c0 = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2344Wn2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2344Wn2(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            C0265Cn2 c0265Cn2D = D63.d(this.V, this.W, this.X, this.Y, this.Z, this.a0);
            C2240Vn2 c2240Vn2 = new C2240Vn2(this.T.f(), Collections.singletonList(c0265Cn2D));
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C1720Qn2(c0265Cn2D, c2240Vn2, null), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C0993Jn2 c0993Jn2 = (C0993Jn2) obj;
        Boolean boolValueOf = Boolean.valueOf(c0993Jn2.a);
        boolean z = c0993Jn2.a;
        CG2 cg2 = this.U;
        String str = c0993Jn2.c;
        this.b0.setValue(new C5911ly1(boolValueOf, z ? cg2.a(new Object[]{c0993Jn2.b, str}, R.string.settings_voice_subagents_works) : cg2.a(new Object[]{str}, R.string.settings_voice_subagents_failed)));
        this.c0.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
