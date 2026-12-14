package defpackage;

/* JADX INFO: renamed from: rs1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7494rs1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public S60 S;
    public long T;
    public int U;
    public final /* synthetic */ C7762ss1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7494rs1(C7762ss1 c7762ss1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c7762ss1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7494rs1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7494rs1(this.V, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        long jLongValue;
        Object objJ;
        S60 s60;
        S60 s61;
        XU xu = XU.O;
        int i = this.U;
        UG2 ug2 = UG2.a;
        if (i == 0) {
            Gg3.i(obj);
            if (this.V.g0 || this.V.d().length() > 0) {
                return ug2;
            }
            InterfaceC0096Ax1 interfaceC0096Ax1 = (InterfaceC0096Ax1) this.V.Q.a();
            if (!(interfaceC0096Ax1 instanceof C9658zx1)) {
                if (!(interfaceC0096Ax1 instanceof C9390yx1)) {
                    throw new C6288nN();
                }
                this.V.h(((C9390yx1) interfaceC0096Ax1).a);
                return ug2;
            }
            S60 s62 = ((C9658zx1) interfaceC0096Ax1).a;
            jLongValue = ((Number) this.V.U.a()).longValue();
            C7762ss1 c7762ss1 = this.V;
            N60 n60 = c7762ss1.P;
            long j = c7762ss1.W;
            C0880Il1 c0880Il1 = C0880Il1.j0;
            this.S = s62;
            this.T = jLongValue;
            this.U = 1;
            objJ = ((C7345rJ1) n60).j(s62, c7762ss1, 60000L, j, c0880Il1, this);
            if (objJ == xu) {
                return xu;
            }
            s60 = s62;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = this.T;
            s60 = this.S;
            Gg3.i(obj);
            jLongValue = j2;
            objJ = obj;
        }
        M60 m60 = (M60) objJ;
        if (m60 instanceof K60) {
            C7762ss1 c7762ss2 = this.V;
            c7762ss2.S.k("VOICE hunter_local warm ok=" + ((K60) m60).a + " ms=" + (((Number) c7762ss2.U.a()).longValue() - jLongValue));
        } else if (AbstractC2894ag3.b(m60, J60.a)) {
            this.V.S.k("VOICE hunter_local warm still loading after 60000ms");
        } else if (m60 instanceof L60) {
            L60 l60 = (L60) m60;
            InterfaceC2043Tq1 interfaceC2043Tq1 = l60.a;
            InterfaceC0096Ax1 interfaceC0096Ax2 = (InterfaceC0096Ax1) this.V.Q.a();
            S60 s63 = null;
            if (interfaceC2043Tq1.equals(C1939Sq1.a) || (interfaceC2043Tq1 instanceof C1835Rq1)) {
                C9658zx1 c9658zx1 = interfaceC0096Ax2 instanceof C9658zx1 ? (C9658zx1) interfaceC0096Ax2 : null;
                if (c9658zx1 != null && (s61 = c9658zx1.a) != null && (!AbstractC2894ag3.b(s61.d(), s60.d()))) {
                    s63 = s61;
                }
            }
            if (s63 != null) {
                InterfaceC0139Bi0 interfaceC0139Bi0 = this.V.S;
                String strB = s60.b();
                String strB2 = s63.b();
                String strB3 = l60.a.b();
                StringBuilder sbN = AbstractC0094Ax.n("VOICE hunter_local warm: pack moved ", strB, " -> ", strB2, " (");
                sbN.append(strB3);
                sbN.append(")");
                interfaceC0139Bi0.k(sbN.toString());
            } else {
                this.V.h(l60.a);
            }
        }
        return ug2;
    }
}
