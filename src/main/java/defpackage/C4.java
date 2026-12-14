package defpackage;

import android.content.Context;
import androidx.compose.material3.internal.a;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class C4 extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4(Object obj, Object obj2, Object obj3, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.U = obj;
        this.V = obj2;
        this.W = obj3;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.S) {
            case 0:
                return new C4((Context) this.U, (C3724dn) this.V, (InterfaceC6123mk1) this.W, (InterfaceC4174fU) obj, 0).u(UG2.a);
            case 1:
                return new C4((C9274yW2) this.U, this.V, (InterfaceC0763Hi0) this.W, (InterfaceC4174fU) obj, 1).u(UG2.a);
            case 2:
                TZ0 tz0 = (TZ0) ((InterfaceC0035Ai0) this.W);
                return new C4((C5730lH1) this.U, (ED0) this.V, tz0, (InterfaceC4174fU) obj, 2).u(UG2.a);
            case 3:
                return new C4((C5730lH1) this.U, (String) this.V, (InterfaceC6123mk1) this.W, (InterfaceC4174fU) obj, 3).u(UG2.a);
            case 4:
                return new C4((C0853Ie2) this.U, (String) this.V, (String) this.W, (InterfaceC4174fU) obj, 4).u(UG2.a);
            case 5:
                return new C4((C0853Ie2) this.U, (C4045f00) this.V, (String) this.W, (InterfaceC4174fU) obj, 5).u(UG2.a);
            case 6:
                return new C4((C0853Ie2) this.U, (C5286jd2) this.V, (String) this.W, (InterfaceC4174fU) obj, 6).u(UG2.a);
            default:
                return new C4((InterfaceC3035bC2) this.U, (String) this.V, (JSONObject) this.W, (InterfaceC4174fU) obj, 7).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object obj2 = this.W;
        Object obj3 = this.V;
        Object obj4 = this.U;
        Object obj5 = XU.O;
        int i = 1;
        switch (this.S) {
            case 0:
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    C3208br2 c3208br2 = C0054An.a;
                    C7540s3 c7540s3 = new C7540s3((InterfaceC6123mk1) obj2, 2);
                    this.T = 1;
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C9348yn((Context) obj4, (C3724dn) obj3, c7540s3, null), this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 1:
                int i3 = this.T;
                if (i3 == 0) {
                    Gg3.i(obj);
                    C9274yW2 c9274yW2 = (C9274yW2) obj4;
                    c9274yW2.v(obj3);
                    C9446z9 c9446z9 = new C9446z9(c9274yW2, i);
                    C9 c9 = new C9((InterfaceC0763Hi0) obj2, c9274yW2, null);
                    this.T = 1;
                    if (a.a(c9446z9, c9, this) == obj5) {
                        return obj5;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            case 2:
                int i4 = this.T;
                if (i4 == 0) {
                    Gg3.i(obj);
                    String str = ((ED0) obj3).a;
                    this.T = 1;
                    C7592sE0 c7592sE0 = C5730lH1.Y;
                    obj = ((C5730lH1) obj4).d(str, true, 0L, this);
                    if (obj != obj5) {
                    }
                    return obj5;
                }
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                obj5 = (SF1) obj;
                if (obj5 instanceof QF1) {
                    ((InterfaceC0035Ai0) obj2).a();
                }
                return obj5;
            case 3:
                int i5 = this.T;
                if (i5 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = ((C5730lH1) obj4).b((String) obj3, this);
                    if (obj != obj5) {
                    }
                    return obj5;
                }
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
                obj5 = (SF1) obj;
                if (obj5 instanceof QF1) {
                    ((InterfaceC6123mk1) obj2).setValue("");
                }
                return obj5;
            case 4:
                int i6 = this.T;
                if (i6 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    C0853Ie2 c0853Ie2 = (C0853Ie2) obj4;
                    c0853Ie2.getClass();
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C1264Md2(null, c0853Ie2, (String) obj3, (String) obj2), this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 5:
                int i7 = this.T;
                if (i7 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    C0853Ie2 c0853Ie3 = (C0853Ie2) obj4;
                    c0853Ie3.getClass();
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C1368Nd2((C4045f00) obj3, c0853Ie3, (String) obj2, null), this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 6:
                int i8 = this.T;
                if (i8 == 0) {
                    Gg3.i(obj);
                    String str2 = ((C5286jd2) obj3).a;
                    this.T = 1;
                    C0853Ie2 c0853Ie4 = (C0853Ie2) obj4;
                    c0853Ie4.getClass();
                    obj = AbstractC5030if3.h(AbstractC5651l00.b, new C2616Zd2(null, c0853Ie4, str2, (String) obj2), this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            default:
                int i9 = this.T;
                if (i9 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = ((InterfaceC3035bC2) obj4).b((String) obj3, (JSONObject) obj2, this);
                    if (obj == obj5) {
                        return obj5;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
        }
    }
}
