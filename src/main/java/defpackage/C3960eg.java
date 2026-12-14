package defpackage;

import java.io.Serializable;

/* JADX INFO: renamed from: eg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3960eg extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public int T;
    public Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3960eg(C6102mg c6102mg, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.S = 0;
        UH0 uh0 = UH0.a;
        this.U = c6102mg;
        this.V = str;
        this.W = str2;
        this.X = uh0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.S) {
            case 0:
                return new C3960eg((C6102mg) this.U, (String) this.V, (String) this.W, (InterfaceC4174fU) obj).u(UG2.a);
            case 1:
                return new C3960eg((C5766lQ1) this.V, (PW) this.W, (C5230jQ1) this.X, (InterfaceC4174fU) obj, 1).u(UG2.a);
            default:
                return new C3960eg((PW) this.V, (PU) this.W, (InterfaceC0555Fi0) this.X, (InterfaceC4174fU) obj, 2).u(UG2.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x007d  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        C5766lQ1 c5766lQ1;
        C5230jQ1 c5230jQ1;
        C4450gW c4450gW;
        Object obj2;
        int iHashCode;
        switch (this.S) {
            case 0:
                XU xu = XU.O;
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    String strD = UH0.d((UH0) this.X, 0L, 3);
                    this.T = 1;
                    C6102mg c6102mg = (C6102mg) this.U;
                    c6102mg.getClass();
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C4496gg(strD, c6102mg, false, (String) this.V, (String) this.W, null), this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 1:
                XU xu2 = XU.O;
                int i2 = this.T;
                C5230jQ1 c5230jQ2 = (C5230jQ1) this.X;
                C5766lQ1 c5766lQ2 = (C5766lQ1) this.V;
                PW pw = (PW) this.W;
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            c5766lQ1 = (C5766lQ1) ((Serializable) this.U);
                            Gg3.i(obj);
                        } else {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c5230jQ2 = (C5230jQ1) ((Serializable) this.U);
                                Gg3.i(obj);
                                c5230jQ2.O = ((Number) obj).intValue();
                                return UG2.a;
                            }
                            c5230jQ1 = (C5230jQ1) ((Serializable) this.U);
                            Gg3.i(obj);
                        }
                        c5230jQ1.O = ((Number) obj).intValue();
                        return UG2.a;
                    }
                    Gg3.i(obj);
                    this.U = c5766lQ2;
                    this.T = 1;
                    obj = pw.h(this);
                    if (obj == xu2) {
                        return xu2;
                    }
                    c5766lQ1 = c5766lQ2;
                    c5766lQ1.O = obj;
                    C1252Ma2 c1252Ma2F = pw.f();
                    this.U = c5230jQ2;
                    this.T = 2;
                    obj = c1252Ma2F.a();
                    if (obj == xu2) {
                        return xu2;
                    }
                    c5230jQ1 = c5230jQ2;
                    c5230jQ1.O = ((Number) obj).intValue();
                    return UG2.a;
                } catch (C4178fV unused) {
                    Object obj3 = c5766lQ2.O;
                    this.U = c5230jQ2;
                    this.T = 3;
                    obj = pw.i(obj3, true, this);
                    if (obj == xu2) {
                        return xu2;
                    }
                }
            default:
                XU xu3 = XU.O;
                int i3 = this.T;
                PW pw2 = (PW) this.V;
                if (i3 != 0) {
                    if (i3 == 1) {
                        Gg3.i(obj);
                    } else {
                        if (i3 != 2) {
                            if (i3 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Object obj4 = this.U;
                            Gg3.i(obj);
                            return obj4;
                        }
                        c4450gW = (C4450gW) this.U;
                        Gg3.i(obj);
                    }
                    obj2 = c4450gW.b;
                    if (obj2 != null) {
                        iHashCode = obj2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    if (iHashCode == c4450gW.c) {
                        throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
                    }
                    if (!AbstractC2894ag3.b(c4450gW.b, obj)) {
                        this.U = obj;
                        this.T = 3;
                        if (pw2.i(obj, true, this) == xu3) {
                            return xu3;
                        }
                    }
                    return obj;
                }
                Gg3.i(obj);
                this.T = 1;
                obj = PW.e(pw2, true, this);
                if (obj == xu3) {
                    return xu3;
                }
                c4450gW = (C4450gW) obj;
                JW jw = new JW((InterfaceC0555Fi0) this.X, c4450gW, null);
                this.U = c4450gW;
                this.T = 2;
                obj = AbstractC5030if3.h((PU) this.W, jw, this);
                if (obj == xu3) {
                    return xu3;
                }
                obj2 = c4450gW.b;
                if (obj2 != null) {
                    iHashCode = obj2.hashCode();
                } else {
                    iHashCode = 0;
                }
                if (iHashCode == c4450gW.c) {
                    throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
                }
                if (!AbstractC2894ag3.b(c4450gW.b, obj)) {
                    this.U = obj;
                    this.T = 3;
                    if (pw2.i(obj, true, this) == xu3) {
                        return xu3;
                    }
                }
                return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3960eg(Object obj, Object obj2, Object obj3, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
    }
}
