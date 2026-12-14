package defpackage;

import android.content.Context;
import androidx.compose.material3.internal.a;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: i7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4883i7 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public int T;
    public final /* synthetic */ Object U;
    public Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4883i7(PW pw, InterfaceC4174fU interfaceC4174fU) {
        super(1, interfaceC4174fU);
        this.S = 5;
        this.U = pw;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new C4883i7((H7) this.V, (String) this.U, interfaceC4174fU, 0).u(UG2.a);
            case 1:
                return new C4883i7((C5495kP2) this.V, (String) this.U, interfaceC4174fU, 1).u(UG2.a);
            case 2:
                return new C4883i7((C9274yW2) this.V, (E9) ((InterfaceC0659Gi0) this.U), interfaceC4174fU, 2).u(UG2.a);
            case 3:
                return new C4883i7((C1801Ri) this.V, (C6586oU1) this.U, interfaceC4174fU, 3).u(UG2.a);
            case 4:
                return new C4883i7((CI) this.V, (DI) this.U, interfaceC4174fU, 4).u(UG2.a);
            case 5:
                return new C4883i7((PW) this.U, interfaceC4174fU).u(UG2.a);
            case 6:
                return new C4883i7((C5730lH1) this.V, (XI1) this.U, interfaceC4174fU, 6).u(UG2.a);
            case 7:
                return new C4883i7((C5730lH1) this.V, (String) this.U, interfaceC4174fU, 7).u(UG2.a);
            case 8:
                return new C4883i7((Context) this.V, (C3724dn) this.U, interfaceC4174fU, 8).u(UG2.a);
            default:
                return new C4883i7((C1488Oh2) this.V, (V03) this.U, interfaceC4174fU, 9).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Throwable th;
        AbstractC2128Ul2 vn1;
        UG2 ug2 = UG2.a;
        Object obj2 = this.U;
        XU xu = XU.O;
        switch (this.S) {
            case 0:
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = H7.n((H7) this.V, (String) obj2, this);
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
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    InterfaceC0145Bj2 interfaceC0145Bj2 = ((C5495kP2) this.V).b;
                    this.T = 1;
                    obj = interfaceC0145Bj2.c((String) obj2, this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 2:
                int i3 = this.T;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                    return ug2;
                }
                Gg3.i(obj);
                C9274yW2 c9274yW2 = (C9274yW2) this.V;
                C9446z9 c9446z9 = new C9446z9(c9274yW2, 0);
                A9 a9 = new A9((E9) ((InterfaceC0659Gi0) obj2), c9274yW2, null);
                this.T = 1;
                return a.a(c9446z9, a9, this) == xu ? xu : ug2;
            case 3:
                int i4 = this.T;
                if (i4 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = ((C1801Ri) this.V).d((C6586oU1) obj2, this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 4:
                int i5 = this.T;
                if (i5 != 0) {
                    if (i5 != 1 && i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                    return ug2;
                }
                Gg3.i(obj);
                CI ci = (CI) this.V;
                if (ci != null) {
                    C9203yF c9203yF = C9203yF.a;
                    this.T = 1;
                    if (c9203yF.u(ci.a, this) != xu) {
                        return ug2;
                    }
                } else {
                    C9203yF c9203yF2 = C9203yF.a;
                    this.T = 2;
                    if (C9203yF.t(c9203yF2, null, ((DI) obj2).a, this, 1) != xu) {
                        return ug2;
                    }
                }
                return xu;
            case 5:
                int i6 = this.T;
                PW pw = (PW) obj2;
                try {
                    if (i6 == 0) {
                        Gg3.i(obj);
                        this.T = 1;
                        obj = PW.e(pw, true, this);
                        if (obj == xu) {
                            return xu;
                        }
                    } else {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            th = (Throwable) this.V;
                            Gg3.i(obj);
                            vn1 = new VN1(((Number) obj).intValue(), th);
                            return new C5911ly1(vn1, Boolean.TRUE);
                        }
                        Gg3.i(obj);
                    }
                    vn1 = (AbstractC2128Ul2) obj;
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    C1252Ma2 c1252Ma2F = pw.f();
                    this.V = th;
                    this.T = 2;
                    obj = c1252Ma2F.a();
                    if (obj == xu) {
                        return xu;
                    }
                }
                return new C5911ly1(vn1, Boolean.TRUE);
            case 6:
                int i7 = this.T;
                if (i7 == 0) {
                    Gg3.i(obj);
                    String str = ((XI1) obj2).a;
                    this.T = 1;
                    obj = ((C5730lH1) this.V).U(str, this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 7:
                int i8 = this.T;
                if (i8 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = ((C5730lH1) this.V).N((String) obj2, this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 8:
                int i9 = this.T;
                if (i9 == 0) {
                    Gg3.i(obj);
                    ConcurrentHashMap concurrentHashMap = AbstractC7740sn.a;
                    Context context = (Context) this.V;
                    C3724dn c3724dn = (C3724dn) obj2;
                    AbstractC7740sn.a(context, c3724dn);
                    C3208br2 c3208br2 = C0054An.a;
                    this.T = 1;
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C9348yn(context, c3724dn, C3673dc.s0, null), this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            default:
                int i10 = this.T;
                if (i10 == 0) {
                    Gg3.i(obj);
                    String str2 = ((C4504gh2) ((V03) obj2)).g;
                    this.T = 1;
                    obj = ((C1488Oh2) this.V).l(str2, this);
                    if (obj == xu) {
                        return xu;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4883i7(Object obj, Object obj2, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.V = obj;
        this.U = obj2;
    }
}
