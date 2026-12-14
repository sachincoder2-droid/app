package defpackage;

import java.util.List;

/* JADX INFO: renamed from: jJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5200jJ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5468kJ U;
    public final /* synthetic */ C3064bK V;
    public final /* synthetic */ String W;
    public final /* synthetic */ List X;
    public final /* synthetic */ C4410gM Y;
    public final /* synthetic */ LJ Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5200jJ(C5468kJ c5468kJ, C3064bK c3064bK, String str, List list, C4410gM c4410gM, LJ lj, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c5468kJ;
        this.V = c3064bK;
        this.W = str;
        this.X = list;
        this.Y = c4410gM;
        this.Z = lj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5200jJ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5200jJ c5200jJ = new C5200jJ(this.U, this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
        c5200jJ.T = obj;
        return c5200jJ;
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        XU xu = XU.O;
        int i = this.S;
        try {
            if (i == 0) {
                Gg3.i(obj);
                C5468kJ c5468kJ = this.U;
                C3064bK c3064bK = this.V;
                String str = this.W;
                List list = this.X;
                C4410gM c4410gM = this.Y;
                LJ lj = this.Z;
                this.S = 1;
                obj = C5468kJ.a(c5468kJ, c3064bK, str, list, c4410gM, lj, this);
                if (obj == xu) {
                    return xu;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            nu1 = (InterfaceC4130fJ) obj;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            nu1 = new C3862eJ(AbstractC1329Mu.h("Kuchh toot gaya: ", thA.getMessage()));
        }
        InterfaceC4130fJ interfaceC4130fJ = (InterfaceC4130fJ) nu1;
        if (interfaceC4130fJ instanceof C3327cJ) {
            C5468kJ.d.y(this.U.a, this.V.a, ((C3327cJ) interfaceC4130fJ).a);
        } else if (interfaceC4130fJ instanceof C3862eJ) {
            C5468kJ.d.y(this.U.a, this.V.a, ((C3862eJ) interfaceC4130fJ).a);
        } else if (interfaceC4130fJ instanceof C3595dJ) {
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.U.c;
            C3595dJ c3595dJ = (C3595dJ) interfaceC4130fJ;
            if (!AbstractC8011tn2.o(c3595dJ.b)) {
                C5468kJ.d.y(this.U.a, this.V.a, c3595dJ.b);
            }
            if (interfaceC0555Fi0 == null) {
                C5468kJ.d.y(this.U.a, this.V.a, "Build yahan se start nahi ho sakti - Maya se bolo \"us website me ye badal do\".");
            } else {
                interfaceC0555Fi0.j(this.V.a, c3595dJ.a);
                C5468kJ.d.y(this.U.a, this.V.a, "Build shuru kar di - Live tab me step-by-step dikhega.");
            }
        }
        C7191qj1 c7191qj1 = C5468kJ.d;
        C5468kJ.e = null;
        return UG2.a;
    }
}
