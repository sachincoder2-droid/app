package defpackage;

import android.os.SystemClock;
import com.getmaya.android.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class GD implements InterfaceC9576ze0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public GD(C3454cm1 c3454cm1, WU wu, WU wu2, String str, C5398k30 c5398k30) {
        this.O = 3;
        this.P = c3454cm1;
        this.Q = wu2;
        this.R = str;
        this.S = c5398k30;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x012b  */
    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        FD fd;
        GD gd;
        boolean z = true;
        switch (this.O) {
            case 0:
                if (interfaceC4174fU instanceof FD) {
                    fd = (FD) interfaceC4174fU;
                    int i = fd.V;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        fd.V = i - Integer.MIN_VALUE;
                    } else {
                        fd = new FD(this, interfaceC4174fU);
                    }
                } else {
                    fd = new FD(this, interfaceC4174fU);
                }
                Object obj2 = fd.T;
                XU xu = XU.O;
                int i2 = fd.V;
                if (i2 == 0) {
                    Gg3.i(obj2);
                    SD0 sd0 = (SD0) ((C5766lQ1) this.P).O;
                    if (sd0 != null) {
                        sd0.g(new VG("Child of the scoped flow was cancelled"));
                        fd.R = this;
                        fd.S = obj;
                        fd.getClass();
                        fd.V = 1;
                        if (sd0.O(fd) == xu) {
                            return xu;
                        }
                    }
                    gd = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = fd.S;
                    gd = fd.R;
                    Gg3.i(obj2);
                }
                ((C5766lQ1) gd.P).O = AbstractC5030if3.f((WU) gd.Q, null, 4, new ED((ID) gd.R, (InterfaceC9576ze0) gd.S, obj, null), 1);
                return UG2.a;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C3875eM0 c3875eM0 = (C3875eM0) this.P;
                if (zBooleanValue && c3875eM0.b()) {
                    C4901iA2 c4901iA2 = (C4901iA2) this.R;
                    AbstractC7404rY0.f((C8382vA2) this.Q, c3875eM0, c4901iA2.l(), (C8593vz0) this.S, c4901iA2.b);
                } else {
                    AbstractC7404rY0.e(c3875eM0);
                }
                return UG2.a;
            case 2:
                InterfaceC5173jC0 interfaceC5173jC0 = (InterfaceC5173jC0) obj;
                boolean z2 = interfaceC5173jC0 instanceof BK1;
                C5230jQ1 c5230jQ1 = (C5230jQ1) this.R;
                C5230jQ1 c5230jQ2 = (C5230jQ1) this.Q;
                C5230jQ1 c5230jQ3 = (C5230jQ1) this.P;
                if (z2) {
                    c5230jQ3.O++;
                } else if ((interfaceC5173jC0 instanceof CK1) || (interfaceC5173jC0 instanceof AK1)) {
                    c5230jQ3.O--;
                } else if (interfaceC5173jC0 instanceof C7493rs0) {
                    c5230jQ2.O++;
                } else if (interfaceC5173jC0 instanceof C7761ss0) {
                    c5230jQ2.O--;
                } else if (interfaceC5173jC0 instanceof C7170qf0) {
                    c5230jQ1.O++;
                } else if (interfaceC5173jC0 instanceof C7437rf0) {
                    c5230jQ1.O--;
                }
                boolean z3 = false;
                boolean z4 = c5230jQ3.O > 0;
                boolean z5 = c5230jQ2.O > 0;
                boolean z6 = c5230jQ1.O > 0;
                C4186fX c4186fX = (C4186fX) this.S;
                if (c4186fX.c0 != z4) {
                    c4186fX.c0 = z4;
                    z3 = true;
                }
                if (c4186fX.d0 != z5) {
                    c4186fX.d0 = z5;
                    z3 = true;
                }
                if (c4186fX.e0 != z6) {
                    c4186fX.e0 = z6;
                } else {
                    z = z3;
                }
                if (z) {
                    B53.a(c4186fX);
                }
                return UG2.a;
            default:
                ((Number) obj).intValue();
                AbstractC2439Xl1 abstractC2439Xl1F = ((C3454cm1) this.P).f();
                if (AbstractC2894ag3.b(abstractC2439Xl1F != null ? abstractC2439Xl1F.V : null, "home")) {
                    C7324rE0 c7324rE0 = MainActivity.n0;
                    if (MainActivity.o0 && AbstractC8319ux2.a()) {
                        C2276Vw2 c2276Vw2 = C2276Vw2.a;
                        if (C2276Vw2.w == 0 || SystemClock.elapsedRealtime() - C2276Vw2.w > 30000) {
                            try {
                                U7.n((WU) this.Q, (String) this.R, (C3454cm1) this.P, (C5398k30) this.S, "terminal");
                                break;
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                return UG2.a;
        }
    }

    public /* synthetic */ GD(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
    }
}
