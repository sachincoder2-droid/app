package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class BS extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BS(Object obj, Object obj2, Object obj3, boolean z, AbstractList abstractList, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.Q = z;
        this.U = abstractList;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        float fFloatValue;
        ArrayList arrayList;
        float fG;
        int iF;
        switch (this.P) {
            case 0:
                List list = (List) this.R;
                ((C6009mK0) obj).j(list.size(), new C2393Xa(7, list), new C2393Xa(8, list), new JN(new PZ0(list, this.Q, (C2628Zg2) this.S, (InterfaceC0139Bi0) this.T, (InterfaceC0035Ai0) this.U), true, -632812321));
                break;
            case 1:
                QU1 qu1 = (QU1) obj;
                float fFloatValue2 = 0.8f;
                InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.T;
                float fFloatValue3 = 1.0f;
                C7195qk1 c7195qk1 = (C7195qk1) this.R;
                boolean z = this.Q;
                if (z) {
                    fFloatValue = ((Boolean) c7195qk1.c.getValue()).booleanValue() ? 1.0f : 0.8f;
                } else {
                    fFloatValue = ((Number) ((ME2) interfaceC2232Vl2).V.getValue()).floatValue();
                }
                qu1.i(fFloatValue);
                if (!z) {
                    fFloatValue2 = ((Number) ((ME2) interfaceC2232Vl2).V.getValue()).floatValue();
                } else if (((Boolean) c7195qk1.c.getValue()).booleanValue()) {
                    fFloatValue2 = 1.0f;
                }
                qu1.l(fFloatValue2);
                if (!z) {
                    fFloatValue3 = ((Number) ((InterfaceC2232Vl2) this.U).getValue()).floatValue();
                } else if (!((Boolean) c7195qk1.c.getValue()).booleanValue()) {
                    fFloatValue3 = 0.0f;
                }
                qu1.b(fFloatValue3);
                qu1.s(((BE2) ((InterfaceC6123mk1) this.S).getValue()).a);
                break;
            case 2:
                ((C4696hQ1) this.R).O = true;
                ((C4696hQ1) this.S).O = true;
                ((C3454cm1) this.T).n((C1192Ll1) obj, this.Q, (C8791wi) this.U);
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                ((MayaAccessibilityService) this.R).getClass();
                C9632zr c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo);
                if (c9632zrE != null) {
                    float f = c9632zrE.a;
                    C9632zr c9632zr = (C9632zr) this.S;
                    C3773dz1 c3773dz1 = new C3773dz1(f / c9632zr.g(), c9632zrE.b / c9632zr.f(), c9632zrE.c / c9632zr.g(), c9632zrE.d / c9632zr.f());
                    if (c3773dz1.c()) {
                        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                        String lowerCase = viewIdResourceName != null ? viewIdResourceName.toLowerCase(Locale.ROOT) : null;
                        if (lowerCase != null) {
                            List list2 = C5379jz1.b;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC5868ln2.x(lowerCase, (String) it.next(), false)) {
                                        ((ArrayList) this.T).add(c3773dz1);
                                    }
                                }
                                if (this.Q) {
                                    arrayList = (ArrayList) this.U;
                                    if (arrayList.isEmpty()) {
                                        fG = c9632zrE.g() / c9632zr.g();
                                        float f2 = c9632zrE.f() / c9632zr.f();
                                        float fG2 = c9632zrE.g();
                                        iF = c9632zrE.f();
                                        if (iF < 1) {
                                            iF = 1;
                                        }
                                        float f3 = fG2 / iF;
                                        if (0.45f <= fG && fG <= 0.95f && 0.2f <= f2 && f2 <= 0.55f && 0.75f <= f3 && f3 <= 1.35f) {
                                            arrayList.add(c3773dz1);
                                        }
                                    }
                                }
                            } else if (this.Q) {
                                arrayList = (ArrayList) this.U;
                                if (arrayList.isEmpty()) {
                                    fG = c9632zrE.g() / c9632zr.g();
                                    float f4 = c9632zrE.f() / c9632zr.f();
                                    float fG3 = c9632zrE.g();
                                    iF = c9632zrE.f();
                                    if (iF < 1) {
                                        iF = 1;
                                    }
                                    float f5 = fG3 / iF;
                                    if (0.45f <= fG) {
                                        arrayList.add(c3773dz1);
                                    }
                                }
                            }
                        } else if (this.Q) {
                            arrayList = (ArrayList) this.U;
                            if (arrayList.isEmpty()) {
                                fG = c9632zrE.g() / c9632zr.g();
                                float f6 = c9632zrE.f() / c9632zr.f();
                                float fG4 = c9632zrE.g();
                                iF = c9632zrE.f();
                                if (iF < 1) {
                                    iF = 1;
                                }
                                float f7 = fG4 / iF;
                                if (0.45f <= fG) {
                                    arrayList.add(c3773dz1);
                                }
                            }
                        }
                    }
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BS(List list, boolean z, C2628Zg2 c2628Zg2, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(1);
        this.P = 0;
        this.R = list;
        this.Q = z;
        this.S = c2628Zg2;
        this.T = interfaceC0139Bi0;
        this.U = interfaceC0035Ai0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BS(boolean z, C7195qk1 c7195qk1, InterfaceC6123mk1 interfaceC6123mk1, ME2 me2, ME2 me3) {
        super(1);
        this.P = 1;
        this.Q = z;
        this.R = c7195qk1;
        this.S = interfaceC6123mk1;
        this.T = me2;
        this.U = me3;
    }
}
