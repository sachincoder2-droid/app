package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: renamed from: Xf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2413Xf extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ MayaAccessibilityService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2413Xf(MayaAccessibilityService mayaAccessibilityService, int i) {
        super(0);
        this.P = i;
        this.Q = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return this.Q.r();
            case 1:
                MayaAccessibilityService mayaAccessibilityService = this.Q;
                return (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService.i(new C5705lB0(mayaAccessibilityService, 0)));
            case 2:
                return new C0623Fz0(this.Q);
            case 3:
                return new C5624kt2(this.Q);
            case 4:
                return C0675Gm0.E(this.Q);
            case 5:
                if (AbstractC2894ag3.b(this.Q.k(), "com.android.vending")) {
                    return Boolean.TRUE;
                }
                return null;
            case 6:
                MayaAccessibilityService mayaAccessibilityService2 = this.Q;
                return (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService2.i(new C5705lB0(mayaAccessibilityService2, 7)));
            case 7:
                MayaAccessibilityService mayaAccessibilityService3 = this.Q;
                ArrayList arrayListI = mayaAccessibilityService3.i(new C5705lB0(mayaAccessibilityService3, 9));
                ArrayList arrayList = new ArrayList();
                Iterator it = arrayListI.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        ArrayList arrayListI2 = mayaAccessibilityService3.i(new C5705lB0(mayaAccessibilityService3, 8));
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = arrayListI2.iterator();
                        while (it2.hasNext()) {
                            CharSequence text = ((AccessibilityNodeInfo) it2.next()).getText();
                            String strD = Jf3.d(text != null ? text.toString() : null);
                            C5911ly1 c5911ly1 = strD != null ? new C5911ly1(strD, strD) : null;
                            if (c5911ly1 != null) {
                                arrayList2.add(c5911ly1);
                            }
                        }
                        ArrayList arrayListC0 = AbstractC6552oM.c0(arrayList2, arrayList);
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : arrayListC0) {
                            if (hashSet.add((String) ((C5911ly1) obj).O)) {
                                arrayList3.add(obj);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            return arrayList3;
                        }
                        return null;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
                    CharSequence text2 = accessibilityNodeInfo.getText();
                    String string = text2 != null ? text2.toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    String strD2 = Jf3.d(AbstractC5868ln2.s0(AbstractC5868ln2.l0(string, (char) 8226, string)).toString());
                    C5911ly1 c5911ly2 = strD2 != null ? new C5911ly1(strD2, accessibilityNodeInfo.getText().toString()) : null;
                    if (c5911ly2 != null) {
                        arrayList.add(c5911ly2);
                    }
                }
                break;
            case 8:
                MayaAccessibilityService mayaAccessibilityService4 = this.Q;
                AccessibilityNodeInfo accessibilityNodeInfoR = mayaAccessibilityService4.r();
                if (accessibilityNodeInfoR == null || !mayaAccessibilityService4.y(accessibilityNodeInfoR)) {
                    return null;
                }
                return accessibilityNodeInfoR;
            case 9:
                MayaAccessibilityService mayaAccessibilityService5 = this.Q;
                AccessibilityNodeInfo accessibilityNodeInfoR2 = mayaAccessibilityService5.r();
                if (accessibilityNodeInfoR2 == null || !mayaAccessibilityService5.y(accessibilityNodeInfoR2)) {
                    return null;
                }
                return accessibilityNodeInfoR2;
            default:
                return Boolean.valueOf(AbstractC2894ag3.b(this.Q.k(), "com.google.android.youtube"));
        }
    }
}
