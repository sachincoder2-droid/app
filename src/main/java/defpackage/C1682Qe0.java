package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import org.json.JSONException;

/* JADX INFO: renamed from: Qe0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1682Qe0 extends AbstractC2352Wp2 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int S;
    public int T;
    public /* synthetic */ Object U;
    public /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1682Qe0(Object obj, InterfaceC4174fU interfaceC4174fU, int i) {
        super(3, interfaceC4174fU);
        this.S = i;
        this.W = obj;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.S) {
            case 0:
                C1682Qe0 c1682Qe0 = new C1682Qe0((InterfaceC0555Fi0) this.W, (InterfaceC4174fU) obj3, 0);
                c1682Qe0.U = (InterfaceC9576ze0) obj;
                c1682Qe0.V = obj2;
                return c1682Qe0.u(UG2.a);
            case 1:
                C1682Qe0 c1682Qe1 = new C1682Qe0((InterfaceC0659Gi0) this.W, (InterfaceC4174fU) obj3, 1);
                c1682Qe1.U = (InterfaceC9576ze0) obj;
                c1682Qe1.V = (Object[]) obj2;
                return c1682Qe1.u(UG2.a);
            case 2:
                C1682Qe0 c1682Qe2 = new C1682Qe0((MayaForegroundService) this.W, (InterfaceC4174fU) obj3, 2);
                c1682Qe2.U = (String) obj;
                c1682Qe2.V = (String) obj2;
                return c1682Qe2.u(UG2.a);
            case 3:
                C1682Qe0 c1682Qe3 = new C1682Qe0((MayaForegroundService) this.W, (InterfaceC4174fU) obj3, 3);
                c1682Qe3.U = (C2608Zb2) obj;
                c1682Qe3.V = (String) obj2;
                return c1682Qe3.u(UG2.a);
            default:
                C1682Qe0 c1682Qe4 = new C1682Qe0((MayaForegroundService) this.W, (InterfaceC4174fU) obj3, 4);
                c1682Qe4.U = (ZQ2) obj;
                c1682Qe4.V = (String) obj2;
                return c1682Qe4.u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        InterfaceC9576ze0 interfaceC9576ze0;
        InterfaceC9576ze0 interfaceC9576ze1;
        switch (this.S) {
            case 0:
                XU xu = XU.O;
                int i = this.T;
                if (i != 0) {
                    if (i == 1) {
                        interfaceC9576ze0 = (InterfaceC9576ze0) this.U;
                        Gg3.i(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(obj);
                    }
                    return UG2.a;
                }
                Gg3.i(obj);
                interfaceC9576ze0 = (InterfaceC9576ze0) this.U;
                Object obj2 = this.V;
                this.U = interfaceC9576ze0;
                this.T = 1;
                obj = ((InterfaceC0555Fi0) this.W).j(obj2, this);
                if (obj == xu) {
                    return xu;
                }
                this.U = null;
                this.T = 2;
                if (interfaceC9576ze0.p(obj, this) == xu) {
                    return xu;
                }
                return UG2.a;
            case 1:
                XU xu2 = XU.O;
                int i2 = this.T;
                if (i2 != 0) {
                    if (i2 == 1) {
                        interfaceC9576ze1 = (InterfaceC9576ze0) this.U;
                        Gg3.i(obj);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(obj);
                    }
                    return UG2.a;
                }
                Gg3.i(obj);
                interfaceC9576ze1 = (InterfaceC9576ze0) this.U;
                Object[] objArr = (Object[]) this.V;
                Object obj3 = objArr[0];
                Object obj4 = objArr[1];
                this.U = interfaceC9576ze1;
                this.T = 1;
                obj = ((InterfaceC0659Gi0) this.W).i(obj3, obj4, this);
                if (obj == xu2) {
                    return xu2;
                }
                this.U = null;
                this.T = 2;
                if (interfaceC9576ze1.p(obj, this) == xu2) {
                    return xu2;
                }
                return UG2.a;
            case 2:
                XU xu3 = XU.O;
                int i3 = this.T;
                if (i3 == 0) {
                    Gg3.i(obj);
                    String str = (String) this.U;
                    String str2 = (String) this.V;
                    this.U = null;
                    this.T = 1;
                    obj = MayaForegroundService.s1((MayaForegroundService) this.W, str, str2, this);
                    if (obj == xu3) {
                        return xu3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 3:
                XU xu4 = XU.O;
                int i4 = this.T;
                if (i4 == 0) {
                    Gg3.i(obj);
                    C2608Zb2 c2608Zb2 = (C2608Zb2) this.U;
                    String str3 = (String) this.V;
                    this.U = null;
                    this.T = 1;
                    obj = MayaForegroundService.V((MayaForegroundService) this.W, c2608Zb2, str3, this);
                    if (obj == xu4) {
                        return xu4;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            default:
                XU xu5 = XU.O;
                int i5 = this.T;
                if (i5 == 0) {
                    Gg3.i(obj);
                    ZQ2 zq2 = (ZQ2) this.U;
                    String str4 = (String) this.V;
                    this.U = null;
                    this.T = 1;
                    if (MayaForegroundService.e((MayaForegroundService) this.W, zq2, str4, this) == xu5) {
                        return xu5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
        }
    }
}
