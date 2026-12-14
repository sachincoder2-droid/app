package defpackage;

import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: renamed from: Od2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1472Od2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public String S;
    public int T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C0853Ie2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1472Od2(InterfaceC4174fU interfaceC4174fU, C0853Ie2 c0853Ie2, String str, String str2) {
        super(2, interfaceC4174fU);
        this.U = str;
        this.V = str2;
        this.W = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C1472Od2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C1472Od2(interfaceC4174fU, this.W, this.U, this.V);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objC;
        String str;
        MH1 mh1;
        XU xu = XU.O;
        int i = this.T;
        EnumC3468cq enumC3468cq = EnumC3468cq.a0;
        String str2 = this.V;
        C0853Ie2 c0853Ie2 = this.W;
        if (i == 0) {
            Gg3.i(obj);
            B01 b01 = B01.a;
            String strA = B01.a(this.U);
            if (strA == null) {
                return new C6358nd2(enumC3468cq);
            }
            C2141Up c2141Up = new C2141Up(str2 == null ? "admin" : str2, str2 == null);
            C7057qE0 c7057qE0 = C0853Ie2.I;
            C0378Dq c0378DqT = c0853Ie2.t();
            this.S = strA;
            this.T = 1;
            objC = c0378DqT.c(strA, c2141Up, this);
            if (objC == xu) {
                return xu;
            }
            str = strA;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = this.S;
            Gg3.i(obj);
            objC = obj;
        }
        InterfaceC4539gq interfaceC4539gq = (InterfaceC4539gq) objC;
        if (interfaceC4539gq instanceof C4003eq) {
            C4003eq c4003eq = (C4003eq) interfaceC4539gq;
            int iOrdinal = c4003eq.a.ordinal();
            C7965td2 c7965td2 = C7965td2.a;
            if (iOrdinal == 5) {
                return str2 == null ? c7965td2 : C9037xd2.a;
            }
            if (iOrdinal != 9) {
                return iOrdinal != 10 ? new C6358nd2(c4003eq.a) : c7965td2;
            }
            return new C7162qd2(60);
        }
        if (!(interfaceC4539gq instanceof C4271fq)) {
            throw new C6288nN();
        }
        C4271fq c4271fq = (C4271fq) interfaceC4539gq;
        C9403z01 c9403z01 = c4271fq.b;
        if (c9403z01 == null) {
            return new C6358nd2(enumC3468cq);
        }
        MH1 mh2 = c0853Ie2.b;
        String str3 = c9403z01.a;
        C5286jd2 c5286jd2E = mh2.e(str3);
        A01 a01 = c4271fq.a;
        MH1 mh3 = c0853Ie2.b;
        int i2 = c9403z01.d;
        if (c5286jd2E != null) {
            mh3.g(new C0317Da2((C4271fq) interfaceC4539gq, c9403z01, str, 3), str3);
            mh1 = mh3;
        } else {
            String str4 = c9403z01.b;
            String str5 = AbstractC8011tn2.o(str4) ? str3 : str4;
            boolean z = a01.c;
            ZB0 zb0 = new ZB0(1, i2, 1);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0, 10));
            YB0 it = zb0.iterator();
            while (it.Q) {
                int iA = it.a();
                arrayList.add(new C5020id2(iA, 24, c9403z01.a, "relay", a01.b(iA) ? "on" : "off"));
            }
            C5286jd2 c5286jd2 = new C5286jd2(c9403z01.a, str5, null, null, null, c9403z01.c, null, c4271fq.c, false, c9403z01.e, z, str, arrayList, 24924);
            mh1 = mh3;
            mh1.k(c5286jd2);
        }
        String lowerCase = str3.toLowerCase(Locale.ROOT);
        c0853Ie2.s.remove(lowerCase);
        c0853Ie2.t.remove(lowerCase);
        c0853Ie2.k(str3, a01.a(i2));
        c0853Ie2.I();
        c0853Ie2.u().i();
        C5286jd2 c5286jd2E2 = mh1.e(str3);
        if (c5286jd2E2 == null) {
            return new C6358nd2(enumC3468cq);
        }
        return new C7697sd2(c5286jd2E2, c5286jd2E == null);
    }
}
