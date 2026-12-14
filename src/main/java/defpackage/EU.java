package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class EU extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EU(C3937eb1 c3937eb1, boolean z, MayaForegroundService mayaForegroundService) {
        super(0);
        this.P = 4;
        this.R = c3937eb1;
        this.Q = z;
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        InterfaceC0141Bi2 interfaceC0141Bi2;
        boolean z;
        Set set;
        Integer num;
        int i;
        CW1 cw1;
        Map map;
        int i2;
        switch (this.P) {
            case 0:
                boolean z2 = !this.Q;
                C3875eM0 c3875eM0 = (C3875eM0) this.R;
                if (!c3875eM0.b()) {
                    ((C0335Df0) this.S).b();
                } else if (z2 && (interfaceC0141Bi2 = c3875eM0.c) != null) {
                    ((C7671sY) interfaceC0141Bi2).b();
                }
                return Boolean.TRUE;
            case 1:
                if (this.Q) {
                    ((DX1) ((U70) this.R).d).e((String) this.S);
                }
                return UG2.a;
            case 2:
                ((InterfaceC6123mk1) this.R).setValue(new C3155bf1());
                ((InterfaceC0139Bi0) this.S).k(Boolean.valueOf(!this.Q));
                return UG2.a;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfoA = BB0.a((BB0) this.R, (MayaAccessibilityService) this.S);
                if (accessibilityNodeInfoA == null) {
                    return null;
                }
                if (accessibilityNodeInfoA.isChecked() == this.Q) {
                    return accessibilityNodeInfoA;
                }
                return null;
            case 4:
                C3937eb1 c3937eb1 = (C3937eb1) this.R;
                if (c3937eb1 != null) {
                    c3937eb1.g0.H0();
                    c3937eb1.B0(((Boolean) MayaForegroundService.c7.getValue()).booleanValue());
                }
                if (this.Q && ((MayaForegroundService) this.S).e0) {
                    MayaForegroundService mayaForegroundService = (MayaForegroundService) this.S;
                    if (mayaForegroundService.g0 == null) {
                        mayaForegroundService.J3();
                    }
                }
                return UG2.a;
            case 5:
                return this.Q ? "" : MayaForegroundService.m((MayaForegroundService) this.R, ((C4205fb1) this.S).h);
            case 6:
                String str = (String) ((AtomicReference) this.S).get();
                GD0 gd0 = MayaForegroundService.T5;
                ((MayaForegroundService) this.R).getClass();
                if (!this.Q) {
                    return str;
                }
                Set set2 = AbstractC4163fR0.a;
                return Z42.i(new C9035xd0(AbstractC5868ln2.R(str), false, C7872tH0.p0), "\n", null, 62);
            case 7:
                return (this.Q || !((WM0) this.R).s()) ? "" : (String) this.S;
            case 8:
                ((InterfaceC0035Ai0) (this.Q ? this.R : this.S)).a();
                return UG2.a;
            case 9:
                if (this.Q) {
                    C5398k30 c5398k30 = (C5398k30) this.R;
                    if (((Boolean) ((InterfaceC0139Bi0) c5398k30.a.d).k(EnumC5666l30.O)).booleanValue()) {
                        AbstractC5030if3.f((WU) this.S, null, 0, new C5863lm1(c5398k30, null), 3);
                    }
                }
                return UG2.a;
            case 10:
                C5730lH1 c5730lH1 = (C5730lH1) this.R;
                FW1 fw1 = (FW1) c5730lH1.h.getValue();
                if (fw1 != null) {
                    FW1 fw2 = AbstractC2894ag3.b(fw1.a, (String) this.S) ? fw1 : null;
                    if (fw2 != null) {
                        if (this.Q) {
                            z = true;
                            set = null;
                            num = null;
                            i = 1;
                            cw1 = null;
                            map = null;
                            i2 = 33545215;
                        } else {
                            z = false;
                            set = null;
                            num = null;
                            i = 4;
                            cw1 = null;
                            map = null;
                            i2 = 33546239;
                        }
                        FW1 fw1A = FW1.a(fw2, null, 0, null, null, null, z, set, num, i, cw1, map, null, null, i2);
                        C2544Yl2 c2544Yl2 = c5730lH1.h;
                        c2544Yl2.getClass();
                        c2544Yl2.j(null, fw1A);
                    }
                }
                return UG2.a;
            default:
                boolean z3 = this.Q;
                ET2 et2 = (ET2) this.S;
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) this.R;
                if (z3) {
                    AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(et2, ":id/menuitem_videocall", mayaAccessibilityService);
                    return accessibilityNodeInfoE == null ? mayaAccessibilityService.o("Video call") : accessibilityNodeInfoE;
                }
                AccessibilityNodeInfo accessibilityNodeInfoE2 = AbstractC8442vP2.e(et2, ":id/menuitem_call", mayaAccessibilityService);
                if (accessibilityNodeInfoE2 != null) {
                    return accessibilityNodeInfoE2;
                }
                AccessibilityNodeInfo accessibilityNodeInfoO = mayaAccessibilityService.o("Voice call");
                return accessibilityNodeInfoO == null ? mayaAccessibilityService.o("Call") : accessibilityNodeInfoO;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EU(Object obj, Object obj2, boolean z, int i) {
        super(0);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EU(boolean z, Object obj, Object obj2, int i) {
        super(0);
        this.P = i;
        this.Q = z;
        this.R = obj;
        this.S = obj2;
    }
}
