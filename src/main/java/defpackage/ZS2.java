package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class ZS2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ ET2 Q;
    public final /* synthetic */ MayaAccessibilityService R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZS2(ET2 et2, MayaAccessibilityService mayaAccessibilityService, int i) {
        super(0);
        this.P = i;
        this.Q = et2;
        this.R = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object next;
        String string;
        String string2;
        CharSequence text;
        String string3;
        switch (this.P) {
            case 0:
                if (this.Q.a0(this.R)) {
                    return Boolean.TRUE;
                }
                return null;
            case 1:
                return this.Q.I(this.R);
            case 2:
                return this.Q.I(this.R);
            case 3:
                ET2 et2 = this.Q;
                MayaAccessibilityService mayaAccessibilityService = this.R;
                if (!et2.m(mayaAccessibilityService) || et2.v(mayaAccessibilityService) == null) {
                    return null;
                }
                C9632zr c9632zrK = mayaAccessibilityService.K();
                int iG = c9632zrK.g();
                C9632zr c9632zrE = MayaAccessibilityService.e(mayaAccessibilityService.q(et2.k().concat(":id/entry")));
                int i = c9632zrE != null ? c9632zrE.b : c9632zrK.d;
                ArrayList<AccessibilityNodeInfo> arrayListI = mayaAccessibilityService.i(C7091qM2.r0);
                ArrayList arrayList = new ArrayList();
                for (AccessibilityNodeInfo accessibilityNodeInfo : arrayListI) {
                    C9632zr c9632zrE2 = MayaAccessibilityService.e(accessibilityNodeInfo);
                    C5911ly1 c5911ly1 = c9632zrE2 != null ? new C5911ly1(accessibilityNodeInfo, c9632zrE2) : null;
                    if (c5911ly1 != null) {
                        arrayList.add(c5911ly1);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    C9632zr c9632zr = (C9632zr) ((C5911ly1) obj).P;
                    if (c9632zr.d() > (((double) iG) * 0.45d) + ((double) 0) && c9632zr.d <= i) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it = arrayList2.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int i2 = ((C9632zr) ((C5911ly1) next).P).d;
                        do {
                            Object next2 = it.next();
                            int i3 = ((C9632zr) ((C5911ly1) next2).P).d;
                            if (i2 < i3) {
                                next = next2;
                                i2 = i3;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                C5911ly1 c5911ly2 = (C5911ly1) next;
                if (c5911ly2 == null) {
                    return null;
                }
                C9632zr c9632zr2 = (C9632zr) c5911ly2.P;
                int iF = c9632zr2.b - (c9632zr2.f() * 2);
                int iMin = Math.min((c9632zr2.f() * 2) + c9632zr2.d, i);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (AccessibilityNodeInfo accessibilityNodeInfo2 : mayaAccessibilityService.i(new WS2(mayaAccessibilityService, iF, iMin, c9632zrK, iG))) {
                    String viewIdResourceName = accessibilityNodeInfo2.getViewIdResourceName();
                    if (viewIdResourceName != null) {
                        String strJ0 = AbstractC5868ln2.j0(viewIdResourceName, '/', viewIdResourceName);
                        if (!(!AbstractC8011tn2.o(strJ0))) {
                            strJ0 = null;
                        }
                        if (strJ0 != null) {
                            arrayList3.add(strJ0);
                        }
                    }
                    CharSequence contentDescription = accessibilityNodeInfo2.getContentDescription();
                    if (contentDescription != null && (string2 = contentDescription.toString()) != null) {
                        if (!(!AbstractC8011tn2.o(string2))) {
                            string2 = null;
                        }
                        if (string2 != null) {
                            arrayList4.add(string2);
                        }
                    }
                    CharSequence text2 = accessibilityNodeInfo2.getText();
                    if (text2 != null && (string = text2.toString()) != null) {
                        if (!(!AbstractC8011tn2.o(string))) {
                            string = null;
                        }
                        if (string != null) {
                            arrayList5.add(string);
                        }
                    }
                }
                return new IO2(arrayList3, arrayList4, arrayList5);
            case 4:
                return this.Q.I(this.R);
            case 5:
                return this.Q.J(this.R);
            case 6:
                ET2 et3 = this.Q;
                String strConcat = et3.k().concat(":id/entry");
                MayaAccessibilityService mayaAccessibilityService2 = this.R;
                AccessibilityNodeInfo accessibilityNodeInfoQ = mayaAccessibilityService2.q(strConcat);
                return accessibilityNodeInfoQ == null ? ET2.a(et3, mayaAccessibilityService2) : accessibilityNodeInfoQ;
            case 7:
                return this.Q.I(this.R);
            case 8:
                return this.Q.v(this.R);
            case 9:
                MayaAccessibilityService mayaAccessibilityService3 = this.R;
                String strJ = mayaAccessibilityService3.J();
                ET2 et4 = this.Q;
                if (AbstractC2894ag3.b(strJ, et4.k())) {
                    return et4.D(mayaAccessibilityService3);
                }
                return null;
            case 10:
                ET2 et5 = this.Q;
                MayaAccessibilityService mayaAccessibilityService4 = this.R;
                if (et5.m(mayaAccessibilityService4) && et5.N(mayaAccessibilityService4) == null) {
                    return Boolean.TRUE;
                }
                return null;
            case 11:
                return this.Q.N(this.R);
            case 12:
                AccessibilityNodeInfo accessibilityNodeInfoQ2 = this.R.q(this.Q.k().concat(":id/recipients"));
                if (accessibilityNodeInfoQ2 == null || (text = accessibilityNodeInfoQ2.getText()) == null || (string3 = text.toString()) == null || !(!AbstractC8011tn2.o(string3))) {
                    return null;
                }
                return string3;
            case TYPE_UINT32_VALUE:
                return this.Q.Y(this.R);
            case TYPE_ENUM_VALUE:
                ET2 et6 = this.Q;
                MayaAccessibilityService mayaAccessibilityService5 = this.R;
                if (et6.m(mayaAccessibilityService5)) {
                    return et6.v(mayaAccessibilityService5);
                }
                return null;
            case TYPE_SFIXED32_VALUE:
                ET2 et7 = this.Q;
                et7.getClass();
                if (AbstractC2894ag3.b(this.R.J(), et7.k())) {
                    return Boolean.TRUE;
                }
                return null;
            case 16:
                String strZ = this.Q.z(this.R);
                if (strZ == null || !(!AbstractC8011tn2.o(strZ))) {
                    return null;
                }
                return strZ;
            case TYPE_SINT32_VALUE:
                ET2 et8 = this.Q;
                et8.getClass();
                if (AbstractC2894ag3.b(this.R.J(), et8.k())) {
                    return Boolean.TRUE;
                }
                return null;
            case TYPE_SINT64_VALUE:
                return this.Q.v(this.R);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return this.Q.N(this.R);
            case 20:
                String strConcat2 = this.Q.k().concat(":id/entry");
                MayaAccessibilityService mayaAccessibilityService6 = this.R;
                AccessibilityNodeInfo accessibilityNodeInfoQ3 = mayaAccessibilityService6.q(strConcat2);
                return accessibilityNodeInfoQ3 == null ? mayaAccessibilityService6.r() : accessibilityNodeInfoQ3;
            default:
                MayaAccessibilityService mayaAccessibilityService7 = this.R;
                String strJ2 = mayaAccessibilityService7.J();
                ET2 et9 = this.Q;
                if (!AbstractC2894ag3.b(strJ2, et9.k())) {
                    return null;
                }
                AccessibilityNodeInfo accessibilityNodeInfoE = AbstractC8442vP2.e(et9, ":id/caption", mayaAccessibilityService7);
                return (accessibilityNodeInfoE == null && (accessibilityNodeInfoE = AbstractC8442vP2.e(et9, ":id/entry", mayaAccessibilityService7)) == null) ? ET2.a(et9, mayaAccessibilityService7) : accessibilityNodeInfoE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZS2(MayaAccessibilityService mayaAccessibilityService, ET2 et2, int i) {
        super(0);
        this.P = i;
        this.R = mayaAccessibilityService;
        this.Q = et2;
    }
}
