package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* JADX INFO: renamed from: ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3128ba extends L0 {
    public final /* synthetic */ C6608oa d;
    public final /* synthetic */ HI0 e;
    public final /* synthetic */ C6608oa f;

    public C3128ba(C6608oa c6608oa, HI0 hi0, C6608oa c6608oa2) {
        this.d = c6608oa;
        this.e = hi0;
        this.f = c6608oa2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    @Override // defpackage.L0
    public final void c(View view, C2979b1 c2979b1) {
        View.AccessibilityDelegate accessibilityDelegate = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo = c2979b1.a;
        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        C6608oa c6608oa = this.d;
        if (c6608oa.d0.t()) {
            accessibilityNodeInfo.setVisibleToUser(false);
        }
        HI0 hi0 = this.e;
        HI0 hi0S = hi0.s();
        while (true) {
            if (hi0S == null) {
                hi0S = null;
                break;
            } else if (hi0S.k0.f(8)) {
                break;
            } else {
                hi0S = hi0S.s();
            }
        }
        Integer numValueOf = hi0S != null ? Integer.valueOf(hi0S.P) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == c6608oa.getSemanticsOwner().a().g) {
                numValueOf = -1;
            }
        } else {
            numValueOf = -1;
        }
        int iIntValue = numValueOf.intValue();
        c2979b1.b = iIntValue;
        C6608oa c6608oa2 = this.f;
        accessibilityNodeInfo.setParent(c6608oa2, iIntValue);
        int i = hi0.P;
        C0106Ba c0106Ba = c6608oa.d0;
        int iE = c0106Ba.C.e(i);
        if (iE != -1) {
            AbstractC1465Oc abstractC1465OcG = AbstractC9167y63.g(c6608oa.getAndroidViewsHandler$ui_release(), iE);
            if (abstractC1465OcG != null) {
                accessibilityNodeInfo.setTraversalBefore(abstractC1465OcG);
            } else {
                accessibilityNodeInfo.setTraversalBefore(c6608oa2, iE);
            }
            C6608oa.a(c6608oa, i, accessibilityNodeInfo, c0106Ba.E);
        }
        int iE2 = c0106Ba.D.e(i);
        if (iE2 != -1) {
            AbstractC1465Oc abstractC1465OcG2 = AbstractC9167y63.g(c6608oa.getAndroidViewsHandler$ui_release(), iE2);
            if (abstractC1465OcG2 != null) {
                accessibilityNodeInfo.setTraversalAfter(abstractC1465OcG2);
            } else {
                accessibilityNodeInfo.setTraversalAfter(c6608oa2, iE2);
            }
            C6608oa.a(c6608oa, i, accessibilityNodeInfo, c0106Ba.F);
        }
    }
}
