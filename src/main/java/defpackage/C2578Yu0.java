package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Yu0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2578Yu0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ CG2 T;
    public final /* synthetic */ C0908Is1 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ Context X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2578Yu0(CG2 cg2, C0908Is1 c0908Is1, boolean z, KF0 kf0, Context context, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = cg2;
        this.U = c0908Is1;
        this.V = z;
        this.W = kf0;
        this.X = context;
        this.Y = str;
        this.Z = interfaceC6123mk1;
        this.a0 = interfaceC6123mk2;
        this.b0 = interfaceC6123mk3;
        this.c0 = interfaceC6123mk4;
        this.d0 = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2578Yu0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1 = this.b0;
        return new C2578Yu0(this.T, this.U, this.V, (KF0) this.W, this.X, this.Y, this.Z, this.a0, interfaceC6123mk1, this.c0, this.d0, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        if (i == 0) {
            Gg3.i(obj);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C2474Xu0 c2474Xu0 = new C2474Xu0(null, this.X, this.Y);
            this.S = 1;
            obj = AbstractC5030if3.h(executorC8203uX, c2474Xu0, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        CG2 cg2 = this.T;
        this.Z.setValue(zBooleanValue ? new C5911ly1(Boolean.TRUE, cg2.a(new Object[]{this.U.a.b}, R.string.settings_voice_hunter_removed)) : new C5911ly1(Boolean.FALSE, cg2.a(new Object[0], R.string.settings_voice_hunter_remove_failed)));
        Boolean bool = Boolean.FALSE;
        this.a0.setValue(bool);
        this.b0.setValue(null);
        this.c0.setValue(bool);
        InterfaceC6123mk1 interfaceC6123mk1 = this.d0;
        interfaceC6123mk1.setValue(Integer.valueOf(Ve3.b(interfaceC6123mk1) + 1));
        if (this.V) {
            this.W.a();
        }
        return UG2.a;
    }
}
