package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: u91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8108u91 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0853Ie2 T;
    public final /* synthetic */ C5286jd2 U;
    public final /* synthetic */ C5020id2 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ C3166bh2 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ Context Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8108u91(C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, C5020id2 c5020id2, boolean z, C3166bh2 c3166bh2, String str, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0853Ie2;
        this.U = c5286jd2;
        this.V = c5020id2;
        this.W = z;
        this.X = c3166bh2;
        this.Y = str;
        this.Z = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8108u91) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8108u91(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        XU xu = XU.O;
        int i = this.S;
        String str = this.Y;
        C3166bh2 c3166bh2 = this.X;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C0853Ie2 c0853Ie2 = this.T;
                String str2 = this.U.a;
                int i2 = this.V.b;
                String str3 = this.W ? "on" : "off";
                this.S = 1;
                c0853Ie2.getClass();
                obj = AbstractC5030if3.h(AbstractC5651l00.b, new C2512Yd2(c0853Ie2, str2, str3, i2, null), this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            InterfaceC0329Dd2 interfaceC0329Dd2 = (InterfaceC0329Dd2) obj;
            if (interfaceC0329Dd2 instanceof C0121Bd2) {
                AbstractC6190n03.h(this.Z, ((C0121Bd2) interfaceC0329Dd2).a());
            }
            c3166bh2.remove(str);
            return UG2.a;
        } catch (Throwable th) {
            c3166bh2.remove(str);
            throw th;
        }
    }
}
