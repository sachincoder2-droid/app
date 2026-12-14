package defpackage;

import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class KF1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ MF1 S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KF1(MF1 mf1, C5730lH1 c5730lH1, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = mf1;
        this.T = c5730lH1;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        KF1 kf1 = (KF1) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        kf1.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new KF1(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        AbstractC4480gc3 hh1;
        Object nu1;
        AbstractC4480gc3 abstractC4480gc3E;
        AbstractC4480gc3 hh2;
        Gg3.i(obj);
        int i = this.S.a;
        C5730lH1 c5730lH1 = this.T;
        int i2 = c5730lH1.G;
        UG2 ug2 = UG2.a;
        if (i == i2) {
            String str = this.U;
            List list = KH1.a;
            try {
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("t");
                if (strOptString.length() == 0) {
                    hh1 = new HH1("no t");
                } else {
                    try {
                        if (strOptString.equals("ok")) {
                            Integer numI = KH1.i("id", jSONObject);
                            if (numI != null) {
                                abstractC4480gc3E = new IH1(numI.intValue(), jSONObject);
                                hh1 = abstractC4480gc3E;
                            } else {
                                hh2 = new HH1("ok without id");
                                hh1 = hh2;
                            }
                        } else {
                            if (strOptString.equals("err")) {
                                Integer numI2 = KH1.i("id", jSONObject);
                                if (numI2 != null) {
                                    int iIntValue = numI2.intValue();
                                    String strOptString2 = jSONObject.optString("code");
                                    if (strOptString2.length() == 0) {
                                        strOptString2 = "unknown";
                                    }
                                    FH1 fh1 = new FH1(iIntValue, strOptString2, jSONObject.optString("msg"), jSONObject.optString("reason"));
                                    fh1.f = jSONObject;
                                    abstractC4480gc3E = fh1;
                                } else {
                                    hh2 = new HH1("err without id");
                                    hh1 = hh2;
                                }
                            } else {
                                abstractC4480gc3E = KH1.e(strOptString, jSONObject);
                            }
                            hh1 = abstractC4480gc3E;
                        }
                    } catch (Exception e) {
                        hh1 = new HH1(NK.g(strOptString, ": ", e.getClass().getSimpleName()));
                    }
                }
            } catch (Exception unused) {
                hh1 = new HH1("not json");
            }
            if (hh1 instanceof IH1) {
                IH1 ih1 = (IH1) hh1;
                InterfaceC4414gN interfaceC4414gN = (InterfaceC4414gN) c5730lH1.T.remove(Integer.valueOf(ih1.b));
                if (interfaceC4414gN != null) {
                    ((C4682hN) interfaceC4414gN).j0(new QF1(ih1.c));
                }
            } else if (hh1 instanceof FH1) {
                FH1 fh2 = (FH1) hh1;
                InterfaceC4414gN interfaceC4414gN2 = (InterfaceC4414gN) c5730lH1.T.remove(Integer.valueOf(fh2.b));
                if (interfaceC4414gN2 != null) {
                    ((C4682hN) interfaceC4414gN2).j0(new OF1(fh2.c, fh2.d, fh2.e, fh2.f));
                }
            } else if (hh1 instanceof GH1) {
                try {
                    c5730lH1.x(((GH1) hh1).b);
                    nu1 = ug2;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                Throwable thA = OU1.a(nu1);
                if (thA != null) {
                    C5730lH1.S("event failed ".concat(thA.getClass().getSimpleName()));
                }
            } else if (hh1 instanceof JH1) {
                JH1 jh1 = (JH1) hh1;
                if (!AbstractC2894ag3.b(jh1.b, c5730lH1.P)) {
                    String str2 = jh1.b;
                    c5730lH1.P = str2;
                    C5730lH1.S("unknown frame ".concat(AbstractC5868ln2.p0(40, str2)));
                }
            } else if (hh1 instanceof HH1) {
                c5730lH1.s++;
                if (c5730lH1.s <= 5 || c5730lH1.s % 100 == 0) {
                    C5730lH1.S("malformed frame #" + c5730lH1.s + " " + AbstractC5868ln2.p0(60, ((HH1) hh1).b));
                }
            }
        }
        return ug2;
    }
}
