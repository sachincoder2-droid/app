package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Collections;

/* JADX INFO: renamed from: lG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5724lG extends AbstractC2352Wp2 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int S;
    public int T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5724lG(Object obj, InterfaceC4174fU interfaceC4174fU, int i) {
        super(1, interfaceC4174fU);
        this.S = i;
        this.U = obj;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC4174fU interfaceC4174fU = (InterfaceC4174fU) obj;
        switch (this.S) {
            case 0:
                return new C5724lG((BI) this.U, interfaceC4174fU, 0).u(UG2.a);
            case 1:
                return new C5724lG((CI) this.U, interfaceC4174fU, 1).u(UG2.a);
            case 2:
                return new C5724lG((C3960eg) ((InterfaceC0139Bi0) this.U), interfaceC4174fU, 2).u(UG2.a);
            case 3:
                return new C5724lG((C5725lG0) this.U, interfaceC4174fU, 3).u(UG2.a);
            case 4:
                return new C5724lG((WM0) this.U, interfaceC4174fU, 4).u(UG2.a);
            case 5:
                return new C5724lG((NR1) this.U, interfaceC4174fU, 5).u(UG2.a);
            case 6:
                return new C5724lG((C4499gg2) this.U, interfaceC4174fU, 6).u(UG2.a);
            case 7:
                return new C5724lG((C8322uy1) this.U, interfaceC4174fU, 7).u(UG2.a);
            case 8:
                return new C5724lG((C1488Oh2) this.U, interfaceC4174fU, 8).u(UG2.a);
            default:
                return new C5724lG((Context) this.U, interfaceC4174fU, 9).u(UG2.a);
        }
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        switch (this.S) {
            case 0:
                XU xu = XU.O;
                int i = this.T;
                if (i == 0) {
                    Gg3.i(obj);
                    C9203yF c9203yF = C9203yF.a;
                    String str = ((BI) this.U).a;
                    this.T = 1;
                    if (C9203yF.t(c9203yF, str, null, this, 2) == xu) {
                        return xu;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            case 1:
                XU xu2 = XU.O;
                int i2 = this.T;
                if (i2 == 0) {
                    Gg3.i(obj);
                    C9203yF c9203yF2 = C9203yF.a;
                    String str2 = ((CI) this.U).a;
                    this.T = 1;
                    if (c9203yF2.u(str2, this) == xu2) {
                        return xu2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            case 2:
                XU xu3 = XU.O;
                int i3 = this.T;
                if (i3 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = ((InterfaceC0139Bi0) this.U).k(this);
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
                    this.T = 1;
                    C5725lG0 c5725lG0 = (C5725lG0) this.U;
                    AccessibilityNodeInfo accessibilityNodeInfoM = c5725lG0.m();
                    if (accessibilityNodeInfoM == null) {
                        obj = c5725lG0.g(this);
                    } else {
                        c5725lG0.a.getClass();
                        obj = MayaAccessibilityService.v(accessibilityNodeInfoM) ? new VF0(AbstractC6079mb1.e("enter (", C5725lG0.p(accessibilityNodeInfoM, -1, 0), ")"), null, true) : new VF0("is field pe keyboard ka enter/go key nahi mila — screen pe uska button (Search, Send, Next) tap karo", "blocked_by_os", false);
                    }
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
            case 4:
                XU xu5 = XU.O;
                int i5 = this.T;
                if (i5 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = ((WM0) this.U).r(this);
                    if (obj == xu5) {
                        return xu5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 5:
                XU xu6 = XU.O;
                int i6 = this.T;
                if (i6 == 0) {
                    Gg3.i(obj);
                    WM0 wm0V = WM0.w.v(((NR1) this.U).a);
                    this.T = 1;
                    obj = wm0V.t(this);
                    if (obj == xu6) {
                        return xu6;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            case 6:
                XU xu7 = XU.O;
                int i7 = this.T;
                if (i7 == 0) {
                    Gg3.i(obj);
                    C8511vf2 c8511vf2 = C8511vf2.a;
                    int i8 = ((C4499gg2) this.U).a;
                    this.T = 1;
                    if (c8511vf2.f(i8, this) == xu7) {
                        return xu7;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            case 7:
                XU xu8 = XU.O;
                int i9 = this.T;
                if (i9 == 0) {
                    Gg3.i(obj);
                    C8511vf2 c8511vf3 = C8511vf2.a;
                    int iH = ((C8322uy1) this.U).h();
                    this.T = 1;
                    if (c8511vf3.f(iH, this) == xu8) {
                        return xu8;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return UG2.a;
            case 8:
                XU xu9 = XU.O;
                int i10 = this.T;
                if (i10 == 0) {
                    Gg3.i(obj);
                    this.T = 1;
                    obj = ((C1488Oh2) this.U).j(this);
                    if (obj == xu9) {
                        return xu9;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                return obj;
            default:
                XU xu10 = XU.O;
                int i11 = this.T;
                if (i11 == 0) {
                    Gg3.i(obj);
                    S72 s72D = S72.g.d((Context) this.U);
                    this.T = 1;
                    obj = AbstractC7301r83.d(s72D.f, this);
                    if (obj == xu10) {
                        return xu10;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
                String str3 = ((C4205fb1) obj).h;
                return AbstractC8011tn2.o(str3) ? Q50.O : Collections.singletonList(AbstractC6128ml2.b(str3));
        }
    }
}
