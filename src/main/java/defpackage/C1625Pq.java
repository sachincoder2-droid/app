package defpackage;

import android.content.Context;

/* JADX INFO: renamed from: Pq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1625Pq implements InterfaceC5485kN0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ C1625Pq(int i, Object obj, Object obj2) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    @Override // defpackage.InterfaceC5485kN0
    public final void w(InterfaceC6289nN0 interfaceC6289nN0, EnumC3077bN0 enumC3077bN0) {
        Object obj = this.Q;
        Object obj2 = this.P;
        switch (this.O) {
            case 0:
                if (enumC3077bN0 == EnumC3077bN0.ON_RESUME && ((EnumC3468cq) ((InterfaceC6123mk1) obj2).getValue()) != null) {
                    AbstractC6494o8.o(1, (C8322uy1) obj);
                    break;
                }
                break;
            case 1:
                if (enumC3077bN0 == EnumC3077bN0.ON_CREATE) {
                    C0068Aq1 c0068Aq1 = (C0068Aq1) obj2;
                    c0068Aq1.e = C8163uN.a.a((AbstractActivityC9503zN) obj);
                    c0068Aq1.e(c0068Aq1.g);
                }
                break;
            case 2:
                int i = AbstractC4107fD0.a[enumC3077bN0.ordinal()];
                C7180qh0 c7180qh0 = (C7180qh0) obj2;
                C6517oD0 c6517oD0 = (C6517oD0) obj;
                if (i == 1) {
                    c7180qh0.c = true;
                    c6517oD0.q = true;
                    c6517oD0.e();
                    break;
                } else if (i == 2 && c7180qh0.c) {
                    c7180qh0.c = false;
                    c7180qh0.d = true;
                    if (c6517oD0.q) {
                        c6517oD0.q = false;
                        c6517oD0.w = true;
                        c6517oD0.e();
                        break;
                    }
                }
                break;
            case 3:
                if (enumC3077bN0 == ((EnumC3077bN0) obj2)) {
                    ((InterfaceC0035Ai0) ((InterfaceC2232Vl2) obj).getValue()).a();
                }
                break;
            case 4:
                if (enumC3077bN0 == EnumC3077bN0.ON_RESUME) {
                    AbstractC5030if3.f((WU) obj2, null, 0, new VY0((C9354yo1) obj, null), 3);
                }
                break;
            case 5:
                int i2 = AbstractC3301cC1.a[enumC3077bN0.ordinal()];
                UK2 uk2 = (UK2) obj;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj2;
                if (i2 == 1) {
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                    uk2.g();
                    break;
                } else if (i2 == 2) {
                    interfaceC6123mk1.setValue(Boolean.FALSE);
                    uk2.f();
                    uk2.j();
                    break;
                }
                break;
            case 6:
                int i3 = AbstractC5698l92.a[enumC3077bN0.ordinal()];
                C4696hQ1 c4696hQ1 = (C4696hQ1) obj2;
                if (i3 == 1) {
                    c4696hQ1.O = true;
                } else if (i3 == 2 && c4696hQ1.O) {
                    c4696hQ1.O = false;
                    ((InterfaceC0035Ai0) ((InterfaceC2232Vl2) obj).getValue()).a();
                }
                break;
            default:
                int i4 = AbstractC5104ix2.a[enumC3077bN0.ordinal()];
                Context context = (Context) obj2;
                if (i4 == 1) {
                    C2276Vw2 c2276Vw2 = C2276Vw2.a;
                    C2276Vw2.o(context, true);
                    C6172mw2 c6172mw2 = AbstractC8051tx2.a;
                    AbstractC6494o8.o(1, (C8322uy1) obj);
                    break;
                } else if (i4 == 2) {
                    C2276Vw2 c2276Vw3 = C2276Vw2.a;
                    C2276Vw2.o(context, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ C1625Pq(UK2 uk2, InterfaceC6123mk1 interfaceC6123mk1) {
        this.O = 5;
        this.Q = uk2;
        this.P = interfaceC6123mk1;
    }
}
