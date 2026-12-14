package defpackage;

import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8483va extends C3514d1 {
    public final /* synthetic */ C0106Ba b;

    public C8483va(C0106Ba c0106Ba) {
        this.b = c0106Ba;
        this.a = new C3246c1(this);
    }

    @Override // defpackage.C3514d1
    public final void a(int i, C2979b1 c2979b1, String str, Bundle bundle) {
        this.b.e(i, c2979b1, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    /* JADX WARN: Code duplicated, block: B:271:0x0580  */
    /* JADX WARN: Code duplicated, block: B:297:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:310:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:390:0x0755  */
    /* JADX WARN: Code duplicated, block: B:391:0x0757  */
    /* JADX WARN: Code duplicated, block: B:393:0x075f  */
    /* JADX WARN: Code duplicated, block: B:400:0x0776  */
    /* JADX WARN: Code duplicated, block: B:403:0x077a A[LOOP:8: B:392:0x075d->B:403:0x077a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:406:0x0782  */
    /* JADX WARN: Code duplicated, block: B:408:0x0788  */
    /* JADX WARN: Code duplicated, block: B:410:0x0792  */
    /* JADX WARN: Code duplicated, block: B:412:0x079a  */
    /* JADX WARN: Code duplicated, block: B:495:0x0980  */
    /* JADX WARN: Code duplicated, block: B:607:0x0bcf  */
    /* JADX WARN: Code duplicated, block: B:653:0x0780 A[EDGE_INSN: B:653:0x0780->B:405:0x0780 BREAK  A[LOOP:8: B:392:0x075d->B:403:0x077a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:654:0x077f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.ArrayList] */
    @Override // defpackage.C3514d1
    public final C2979b1 b(int i) {
        C6608oa c6608oa;
        C2979b1 c2979b1;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C6477o42 c6477o42;
        C5137j42 c5137j42;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        boolean z;
        C2979b1 c2979b2;
        int i2;
        C6608oa c6608oa2;
        C2979b1 c2979b3;
        AbstractC1465Oc abstractC1465OcG;
        C6284nM c6284nM;
        int i3;
        HI0 hi0S;
        C5137j42 c5137j42O;
        boolean zB;
        Object obj;
        C5137j42 c5137j42O2;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean zBooleanValue;
        Q50 q50;
        List list;
        ?? arrayList;
        C2231Vl1 c2231Vl1;
        Q50 q51;
        int i4;
        int i5;
        InterfaceC6289nN0 interfaceC6289nN0;
        C6825pN0 c6825pN0F;
        C0106Ba c0106Ba = this.b;
        C6608oa c6608oa3 = c0106Ba.d;
        C2860aa viewTreeOwners = c6608oa3.getViewTreeOwners();
        if (((viewTreeOwners == null || (interfaceC6289nN0 = viewTreeOwners.a) == null || (c6825pN0F = interfaceC6289nN0.f()) == null) ? null : c6825pN0F.d) == EnumC3344cN0.O) {
            i2 = i;
            c2979b3 = null;
        } else {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
            C2979b1 c2979b4 = new C2979b1(accessibilityNodeInfoObtain);
            AccessibilityNodeInfo accessibilityNodeInfo3 = c2979b4.a;
            C7013q42 c7013q42 = (C7013q42) c0106Ba.o().f(i);
            if (c7013q42 == null) {
                i2 = i;
                c2979b3 = null;
            } else {
                C6477o42 c6477o43 = c7013q42.a;
                if (i == -1) {
                    Object parentForAccessibility = c6608oa3.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    c2979b4.b = -1;
                    accessibilityNodeInfoObtain.setParent(view);
                } else {
                    C6477o42 c6477o42J = c6477o43.j();
                    Integer numValueOf = c6477o42J != null ? Integer.valueOf(c6477o42J.g) : null;
                    if (numValueOf == null) {
                        Cf3.e("semanticsNode " + i + " has null parent");
                        throw null;
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == c6608oa3.getSemanticsOwner().a().g) {
                        iIntValue = -1;
                    }
                    c2979b4.b = iIntValue;
                    accessibilityNodeInfoObtain.setParent(c6608oa3, iIntValue);
                }
                c2979b4.c = i;
                accessibilityNodeInfoObtain.setSource(c6608oa3, i);
                accessibilityNodeInfoObtain.setBoundsInScreen(c0106Ba.f(c7013q42));
                c2979b4.g("android.view.View");
                if (c6477o43.d.O.containsKey(C7548s42.x)) {
                    c2979b4.g("android.widget.EditText");
                }
                C8352v42 c8352v42 = C7548s42.u;
                C5137j42 c5137j43 = c6477o43.d;
                if (c5137j43.O.containsKey(c8352v42)) {
                    c2979b4.g("android.widget.TextView");
                }
                C8352v42 c8352v43 = C7548s42.s;
                LinkedHashMap linkedHashMap = c5137j43.O;
                Object obj2 = linkedHashMap.get(c8352v43);
                if (obj2 == null) {
                    obj2 = null;
                }
                C6058mW1 c6058mW1 = (C6058mW1) obj2;
                if (c6058mW1 != null) {
                    if (c6477o43.e) {
                        i5 = 4;
                    } else {
                        i5 = 4;
                        if (C6477o42.h(c6477o43, true, 4).isEmpty()) {
                        }
                    }
                    int i6 = c6058mW1.a;
                    if (C6058mW1.a(i6, i5)) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c6608oa3.getContext().getResources().getString(R.string.tab));
                    } else if (C6058mW1.a(i6, 2)) {
                        accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c6608oa3.getContext().getResources().getString(R.string.switch_role));
                    } else {
                        String strJ = AbstractC9167y63.j(i6);
                        if (!C6058mW1.a(i6, 5) || c6477o43.n() || c5137j43.P) {
                            c2979b4.g(strJ);
                        }
                    }
                }
                if (linkedHashMap.containsKey(AbstractC4871i42.i)) {
                    c2979b4.g("android.widget.EditText");
                }
                if (linkedHashMap.containsKey(c8352v42)) {
                    c2979b4.g("android.widget.TextView");
                }
                accessibilityNodeInfoObtain.setPackageName(c6608oa3.getContext().getPackageName());
                accessibilityNodeInfoObtain.setImportantForAccessibility(AbstractC9167y63.f(c6477o43));
                List listH = C6477o42.h(c6477o43, true, 4);
                int size = listH.size();
                for (int i7 = 0; i7 < size; i7++) {
                    C6477o42 c6477o44 = (C6477o42) listH.get(i7);
                    if (c0106Ba.o().b(c6477o44.g)) {
                        AbstractC1465Oc abstractC1465Oc = c6608oa3.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(c6477o44.c);
                        int i8 = c6477o44.g;
                        if (i8 != -1) {
                            if (abstractC1465Oc != null) {
                                accessibilityNodeInfoObtain.addChild(abstractC1465Oc);
                            } else {
                                accessibilityNodeInfoObtain.addChild(c6608oa3, i8);
                            }
                        }
                    }
                }
                if (i == c0106Ba.n) {
                    accessibilityNodeInfo3.setAccessibilityFocused(true);
                    c2979b4.a(V0.d);
                } else {
                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                    c2979b4.a(V0.c);
                }
                C0950Jd c0950JdR = C0106Ba.r(c6477o43);
                if (c0950JdR != null) {
                    c6608oa3.getFontFamilyResolver();
                    GY density = c6608oa3.getDensity();
                    String str = c0950JdR.O;
                    SpannableString spannableString2 = new SpannableString(str);
                    List list2 = c0950JdR.P;
                    if (list2 != null) {
                        int size2 = list2.size();
                        int i9 = 0;
                        while (i9 < size2) {
                            int i10 = size2;
                            C0846Id c0846Id = (C0846Id) list2.get(i9);
                            List list3 = list2;
                            C7192qj2 c7192qj2 = (C7192qj2) c0846Id.a;
                            C6608oa c6608oa4 = c6608oa3;
                            C2979b1 c2979b5 = c2979b4;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            long jA = c7192qj2.a.a();
                            InterfaceC7578sA2 im = c7192qj2.a;
                            C6477o42 c6477o45 = c6477o43;
                            C5137j42 c5137j44 = c5137j43;
                            if (!C8427vM.c(jA, im.a())) {
                                im = jA != 16 ? new IM(jA) : C7310rA2.a;
                            }
                            long jA2 = im.a();
                            int i11 = c0846Id.b;
                            int i12 = c0846Id.c;
                            AbstractC5659l13.d(spannableString2, jA2, i11, i12);
                            AbstractC5659l13.e(spannableString2, c7192qj2.b, density, i11, i12);
                            C1794Rg0 c1794Rg0 = c7192qj2.c;
                            C1378Ng0 c1378Ng0 = c7192qj2.d;
                            if (c1794Rg0 == null && c1378Ng0 == null) {
                                i4 = 33;
                            } else {
                                if (c1794Rg0 == null) {
                                    c1794Rg0 = C1794Rg0.S;
                                }
                                StyleSpan styleSpan = new StyleSpan(AbstractC3399ca3.e(c1378Ng0 != null ? c1378Ng0.a : 0, c1794Rg0));
                                i4 = 33;
                                spannableString2.setSpan(styleSpan, i11, i12, 33);
                            }
                            C0521Ez2 c0521Ez2 = c7192qj2.m;
                            if (c0521Ez2 != null) {
                                int i13 = c0521Ez2.a;
                                if ((i13 | 1) == i13) {
                                    spannableString2.setSpan(new UnderlineSpan(), i11, i12, i4);
                                }
                                if ((i13 | 2) == i13) {
                                    spannableString2.setSpan(new StrikethroughSpan(), i11, i12, i4);
                                }
                            }
                            C7846tA2 c7846tA2 = c7192qj2.j;
                            if (c7846tA2 != null) {
                                spannableString2.setSpan(new ScaleXSpan(c7846tA2.a), i11, i12, i4);
                            }
                            C9516zQ0 c9516zQ0 = c7192qj2.k;
                            if (c9516zQ0 != null) {
                                spannableString2.setSpan(DQ0.a.a(c9516zQ0), i11, i12, i4);
                            }
                            long j = c7192qj2.l;
                            if (j != 16) {
                                spannableString2.setSpan(new BackgroundColorSpan(Qh3.n(j)), i11, i12, i4);
                            }
                            i9++;
                            size2 = i10;
                            list2 = list3;
                            c6608oa3 = c6608oa4;
                            c2979b4 = c2979b5;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                            c6477o43 = c6477o45;
                            c5137j43 = c5137j44;
                        }
                    }
                    c6608oa = c6608oa3;
                    c2979b1 = c2979b4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    c6477o42 = c6477o43;
                    c5137j42 = c5137j43;
                    int length = str.length();
                    Q50 q52 = Q50.O;
                    List list4 = c0950JdR.R;
                    if (list4 != null) {
                        ArrayList arrayList2 = new ArrayList(list4.size());
                        int size3 = list4.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Object obj3 = list4.get(i14);
                            C0846Id c0846Id2 = (C0846Id) obj3;
                            if (c0846Id2.a instanceof C6815pK2) {
                                q51 = q52;
                                if (AbstractC1054Kd.c(0, length, c0846Id2.b, c0846Id2.c)) {
                                    arrayList2.add(obj3);
                                }
                            } else {
                                q51 = q52;
                            }
                            i14++;
                            q52 = q51;
                        }
                        q50 = q52;
                        list = arrayList2;
                    } else {
                        q50 = q52;
                        list = q50;
                    }
                    int size4 = list.size();
                    for (int i15 = 0; i15 < size4; i15++) {
                        C0846Id c0846Id3 = (C0846Id) list.get(i15);
                        C6815pK2 c6815pK2 = (C6815pK2) c0846Id3.a;
                        if (!(c6815pK2 instanceof C6815pK2)) {
                            throw new C6288nN();
                        }
                        spannableString2.setSpan(new TtsSpan.VerbatimBuilder(c6815pK2.a).build(), c0846Id3.b, c0846Id3.c, 33);
                    }
                    int length2 = str.length();
                    if (list4 != null) {
                        arrayList = new ArrayList(list4.size());
                        int size5 = list4.size();
                        for (int i16 = 0; i16 < size5; i16++) {
                            Object obj4 = list4.get(i16);
                            C0846Id c0846Id4 = (C0846Id) obj4;
                            if ((c0846Id4.a instanceof LI2) && AbstractC1054Kd.c(0, length2, c0846Id4.b, c0846Id4.c)) {
                                arrayList.add(obj4);
                            }
                        }
                    } else {
                        arrayList = q50;
                    }
                    int size6 = arrayList.size();
                    int i17 = 0;
                    while (true) {
                        c2231Vl1 = c0106Ba.G;
                        if (i17 >= size6) {
                            break;
                        }
                        C0846Id c0846Id5 = (C0846Id) arrayList.get(i17);
                        LI2 li2 = (LI2) c0846Id5.a;
                        WeakHashMap weakHashMap = (WeakHashMap) c2231Vl1.P;
                        Object uRLSpan = weakHashMap.get(li2);
                        if (uRLSpan == null) {
                            uRLSpan = new URLSpan(li2.a);
                            weakHashMap.put(li2, uRLSpan);
                        }
                        spannableString2.setSpan((URLSpan) uRLSpan, c0846Id5.b, c0846Id5.c, 33);
                        i17++;
                    }
                    List listA = c0950JdR.a(str.length());
                    int size7 = listA.size();
                    for (int i18 = 0; i18 < size7; i18++) {
                        C0846Id c0846Id6 = (C0846Id) listA.get(i18);
                        Object obj5 = c0846Id6.a;
                        NN0 nn0 = (NN0) obj5;
                        boolean z5 = nn0 instanceof MN0;
                        int i19 = c0846Id6.c;
                        int i20 = c0846Id6.b;
                        if (z5) {
                            nn0.getClass();
                            MN0 mn0 = (MN0) obj5;
                            C0846Id c0846Id7 = new C0846Id(mn0, i20, i19);
                            WeakHashMap weakHashMap2 = (WeakHashMap) c2231Vl1.Q;
                            Object uRLSpan2 = weakHashMap2.get(c0846Id7);
                            if (uRLSpan2 == null) {
                                uRLSpan2 = new URLSpan(mn0.a);
                                weakHashMap2.put(c0846Id7, uRLSpan2);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan2, i20, i19, 33);
                        } else {
                            WeakHashMap weakHashMap3 = (WeakHashMap) c2231Vl1.R;
                            Object vp = weakHashMap3.get(c0846Id6);
                            if (vp == null) {
                                vp = new VP(nn0);
                                weakHashMap3.put(c0846Id6, vp);
                            }
                            spannableString2.setSpan((ClickableSpan) vp, i20, i19, 33);
                        }
                    }
                    spannableString = (SpannableString) C0106Ba.L(spannableString2);
                } else {
                    c6608oa = c6608oa3;
                    c2979b1 = c2979b4;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    c6477o42 = c6477o43;
                    c5137j42 = c5137j43;
                    spannableString = null;
                }
                accessibilityNodeInfoObtain.setText(spannableString);
                C8352v42 c8352v44 = C7548s42.D;
                if (linkedHashMap.containsKey(c8352v44)) {
                    accessibilityNodeInfoObtain.setContentInvalid(true);
                    Object obj6 = linkedHashMap.get(c8352v44);
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    accessibilityNodeInfoObtain.setError((CharSequence) obj6);
                }
                C6477o42 c6477o46 = c6477o42;
                String strQ = c0106Ba.q(c6477o46);
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    W0.c(accessibilityNodeInfo2, strQ);
                } else {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strQ);
                }
                accessibilityNodeInfoObtain.setCheckable(C0106Ba.p(c6477o46));
                Object obj7 = linkedHashMap.get(C7548s42.B);
                if (obj7 == null) {
                    obj7 = null;
                }
                EnumC2767aC2 enumC2767aC2 = (EnumC2767aC2) obj7;
                if (enumC2767aC2 != null) {
                    if (enumC2767aC2 == EnumC2767aC2.O) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (enumC2767aC2 == EnumC2767aC2.P) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Object obj8 = linkedHashMap.get(C7548s42.A);
                if (obj8 == null) {
                    obj8 = null;
                }
                Boolean bool = (Boolean) obj8;
                if (bool != null) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    if (c6058mW1 == null ? false : C6058mW1.a(c6058mW1.a, 4)) {
                        accessibilityNodeInfoObtain.setSelected(zBooleanValue2);
                    } else {
                        accessibilityNodeInfo2.setChecked(zBooleanValue2);
                    }
                }
                C5137j42 c5137j45 = c5137j42;
                if (!c5137j45.P || C6477o42.h(c6477o46, true, 4).isEmpty()) {
                    Object obj9 = linkedHashMap.get(C7548s42.a);
                    if (obj9 == null) {
                        obj9 = null;
                    }
                    List list5 = (List) obj9;
                    accessibilityNodeInfoObtain.setContentDescription(list5 != null ? (String) AbstractC6552oM.K(list5) : null);
                }
                Object obj10 = linkedHashMap.get(C7548s42.t);
                if (obj10 == null) {
                    obj10 = null;
                }
                String str2 = (String) obj10;
                if (str2 != null) {
                    C6477o42 c6477o42J2 = c6477o46;
                    while (true) {
                        if (c6477o42J2 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        C8352v42 c8352v45 = AbstractC7816t42.a;
                        C5137j42 c5137j46 = c6477o42J2.d;
                        if (c5137j46.O.containsKey(c8352v45)) {
                            zBooleanValue = ((Boolean) c5137j46.e(c8352v45)).booleanValue();
                            break;
                        }
                        c6477o42J2 = c6477o42J2.j();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfoObtain.setViewIdResourceName(str2);
                    }
                }
                C8352v42 c8352v46 = C7548s42.a;
                Object obj11 = linkedHashMap.get(C7548s42.h);
                if (obj11 == null) {
                    obj11 = null;
                }
                if (((UG2) obj11) != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo2.setHeading(true);
                    } else {
                        Bundle extras = accessibilityNodeInfo2.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)) | 2);
                        }
                    }
                }
                accessibilityNodeInfoObtain.setPassword(linkedHashMap.containsKey(C7548s42.C));
                accessibilityNodeInfoObtain.setEditable(linkedHashMap.containsKey(C7548s42.F));
                Object obj12 = linkedHashMap.get(C7548s42.G);
                if (obj12 == null) {
                    obj12 = null;
                }
                Integer num = (Integer) obj12;
                accessibilityNodeInfoObtain.setMaxTextLength(num != null ? num.intValue() : -1);
                accessibilityNodeInfoObtain.setEnabled(V93.h(c6477o46));
                C8352v42 c8352v47 = C7548s42.k;
                accessibilityNodeInfoObtain.setFocusable(linkedHashMap.containsKey(c8352v47));
                if (accessibilityNodeInfoObtain.isFocusable()) {
                    accessibilityNodeInfoObtain.setFocused(((Boolean) c5137j45.e(c8352v47)).booleanValue());
                    if (accessibilityNodeInfoObtain.isFocused()) {
                        accessibilityNodeInfo2.addAction(2);
                    } else {
                        accessibilityNodeInfo2.addAction(1);
                    }
                }
                AbstractC0472En1 abstractC0472En1C = c6477o46.c();
                if (abstractC0472En1C != null ? abstractC0472En1C.g1() : false) {
                    z = false;
                } else if (c5137j45.O.containsKey(C7548s42.m)) {
                    z = false;
                } else {
                    z = true;
                }
                accessibilityNodeInfo2.setVisibleToUser(z);
                Object obj13 = linkedHashMap.get(C7548s42.j);
                if (obj13 == null) {
                    obj13 = null;
                }
                if (((C4155fP0) obj13) != null) {
                    accessibilityNodeInfoObtain.setLiveRegion(1);
                }
                accessibilityNodeInfo2.setClickable(false);
                Object obj14 = linkedHashMap.get(AbstractC4871i42.b);
                if (obj14 == null) {
                    obj14 = null;
                }
                I0 i0 = (I0) obj14;
                if (i0 == null) {
                    c2979b2 = c2979b1;
                } else {
                    Object obj15 = linkedHashMap.get(C7548s42.A);
                    if (obj15 == null) {
                        obj15 = null;
                    }
                    boolean zB2 = AbstractC2894ag3.b(obj15, Boolean.TRUE);
                    if (c6058mW1 == null ? false : C6058mW1.a(c6058mW1.a, 4)) {
                        z4 = true;
                    } else if (c6058mW1 == null ? false : C6058mW1.a(c6058mW1.a, 3)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    accessibilityNodeInfo2.setClickable(!z4 || (z4 && !zB2));
                    if (V93.h(c6477o46) && accessibilityNodeInfoObtain.isClickable()) {
                        V0 v0 = new V0(null, 16, i0.a, null);
                        c2979b2 = c2979b1;
                        c2979b2.a(v0);
                    } else {
                        c2979b2 = c2979b1;
                    }
                }
                accessibilityNodeInfo2.setLongClickable(false);
                Object obj16 = linkedHashMap.get(AbstractC4871i42.c);
                if (obj16 == null) {
                    obj16 = null;
                }
                I0 i1 = (I0) obj16;
                if (i1 != null) {
                    accessibilityNodeInfo2.setLongClickable(true);
                    if (V93.h(c6477o46)) {
                        c2979b2.a(new V0(null, 32, i1.a, null));
                    }
                }
                Object obj17 = linkedHashMap.get(AbstractC4871i42.o);
                if (obj17 == null) {
                    obj17 = null;
                }
                I0 i21 = (I0) obj17;
                if (i21 != null) {
                    c2979b2.a(new V0(null, 16384, i21.a, null));
                }
                if (V93.h(c6477o46)) {
                    Object obj18 = linkedHashMap.get(AbstractC4871i42.i);
                    if (obj18 == null) {
                        obj18 = null;
                    }
                    I0 i22 = (I0) obj18;
                    if (i22 != null) {
                        c2979b2.a(new V0(null, 2097152, i22.a, null));
                    }
                    Object obj19 = linkedHashMap.get(AbstractC4871i42.n);
                    if (obj19 == null) {
                        obj19 = null;
                    }
                    I0 i23 = (I0) obj19;
                    if (i23 != null) {
                        c2979b2.a(new V0(null, android.R.id.accessibilityActionImeEnter, i23.a, null));
                    }
                    Object obj20 = linkedHashMap.get(AbstractC4871i42.p);
                    if (obj20 == null) {
                        obj20 = null;
                    }
                    I0 i24 = (I0) obj20;
                    if (i24 != null) {
                        c2979b2.a(new V0(null, 65536, i24.a, null));
                    }
                    Object obj21 = linkedHashMap.get(AbstractC4871i42.q);
                    if (obj21 == null) {
                        obj21 = null;
                    }
                    I0 i25 = (I0) obj21;
                    if (i25 != null && accessibilityNodeInfoObtain.isFocused()) {
                        ClipDescription primaryClipDescription = c6608oa.m6getClipboardManager().a.getPrimaryClipDescription();
                        if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                            c2979b2.a(new V0(null, 32768, i25.a, null));
                        }
                    }
                }
                String strS = C0106Ba.s(c6477o46);
                if (!(strS == null || strS.length() == 0)) {
                    accessibilityNodeInfoObtain.setTextSelection(c0106Ba.n(c6477o46), c0106Ba.m(c6477o46));
                    Object obj22 = linkedHashMap.get(AbstractC4871i42.h);
                    if (obj22 == null) {
                        obj22 = null;
                    }
                    I0 i26 = (I0) obj22;
                    c2979b2.a(new V0(null, 131072, i26 != null ? i26.a : null, null));
                    accessibilityNodeInfo2.addAction(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                    accessibilityNodeInfo2.addAction(512);
                    accessibilityNodeInfo2.setMovementGranularities(11);
                    Object obj23 = linkedHashMap.get(C7548s42.a);
                    if (obj23 == null) {
                        obj23 = null;
                    }
                    List list6 = (List) obj23;
                    if (list6 == null || list6.isEmpty()) {
                        if (c5137j45.O.containsKey(AbstractC4871i42.a)) {
                            if (!c6477o46.d.O.containsKey(C7548s42.x)) {
                                hi0S = c6477o46.c.s();
                                while (true) {
                                    if (hi0S == null) {
                                        hi0S = null;
                                        break;
                                    }
                                    c5137j42O2 = hi0S.o();
                                    if (c5137j42O2 != null) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        break;
                                        break;
                                    }
                                    hi0S = hi0S.s();
                                }
                                if (hi0S != null) {
                                    c5137j42O = hi0S.o();
                                    if (c5137j42O != null) {
                                        obj = c5137j42O.O.get(C7548s42.k);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        zB = AbstractC2894ag3.b(obj, Boolean.TRUE);
                                    } else {
                                        zB = false;
                                    }
                                    if (zB) {
                                    }
                                }
                            } else if (AbstractC2894ag3.b(Mh3.c(c6477o46.d, C7548s42.k), Boolean.TRUE)) {
                                hi0S = c6477o46.c.s();
                                while (true) {
                                    if (hi0S == null) {
                                        hi0S = null;
                                        break;
                                    }
                                    c5137j42O2 = hi0S.o();
                                    if (c5137j42O2 != null || !c5137j42O2.P) {
                                        z2 = false;
                                    } else if (c5137j42O2.O.containsKey(C7548s42.x)) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        break;
                                    }
                                    hi0S = hi0S.s();
                                }
                                if (hi0S != null) {
                                    c5137j42O = hi0S.o();
                                    if (c5137j42O != null) {
                                        obj = c5137j42O.O.get(C7548s42.k);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        zB = AbstractC2894ag3.b(obj, Boolean.TRUE);
                                    } else {
                                        zB = false;
                                    }
                                    z3 = zB ? false : true;
                                }
                            }
                            if (!z3) {
                                accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo2.getMovementGranularities() | 20);
                            }
                        }
                    }
                }
                int i27 = Build.VERSION.SDK_INT;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add("androidx.compose.ui.semantics.id");
                CharSequence charSequenceE = c2979b2.e();
                if (!(charSequenceE == null || charSequenceE.length() == 0)) {
                    if (c5137j45.O.containsKey(AbstractC4871i42.a)) {
                        arrayList3.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                }
                if (c5137j45.O.containsKey(C7548s42.t)) {
                    arrayList3.add("androidx.compose.ui.semantics.testTag");
                }
                c2979b2.f(arrayList3);
                TL1 tl1 = (TL1) Mh3.c(c5137j45, C7548s42.c);
                if (tl1 != null) {
                    C8352v42 c8352v48 = AbstractC4871i42.g;
                    if (c5137j45.O.containsKey(c8352v48)) {
                        c2979b2.g("android.widget.SeekBar");
                    } else {
                        c2979b2.g("android.widget.ProgressBar");
                    }
                    TL1 tl2 = TL1.d;
                    float f = tl1.a;
                    C7875tI c7875tI = tl1.b;
                    if (tl1 != tl2) {
                        c2979b2.h(new C2711a1(AccessibilityNodeInfo.RangeInfo.obtain(1, Float.valueOf(c7875tI.a).floatValue(), Float.valueOf(c7875tI.b).floatValue(), f)));
                    }
                    if (c5137j45.O.containsKey(c8352v48) && V93.h(c6477o46)) {
                        if (f < AbstractC9316yf3.b(Float.valueOf(c7875tI.b).floatValue(), Float.valueOf(c7875tI.a).floatValue())) {
                            c2979b2.a(V0.e);
                        }
                        if (f > AbstractC9316yf3.e(Float.valueOf(c7875tI.a).floatValue(), Float.valueOf(c7875tI.b).floatValue())) {
                            c2979b2.a(V0.f);
                        }
                    }
                }
                AbstractC7947ta.a(c2979b2, c6477o46);
                C6284nM c6284nM2 = (C6284nM) Mh3.c(c6477o46.i(), C7548s42.f);
                if (c6284nM2 != null) {
                    accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(c6284nM2.a, c6284nM2.b, false, 0));
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    if (Mh3.c(c6477o46.i(), C7548s42.e) != null) {
                        List listH2 = C6477o42.h(c6477o46, true, 4);
                        int size8 = listH2.size();
                        for (int i28 = 0; i28 < size8; i28++) {
                            C6477o42 c6477o47 = (C6477o42) listH2.get(i28);
                            if (c6477o47.i().O.containsKey(C7548s42.A)) {
                                arrayList4.add(c6477o47);
                            }
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        boolean zB3 = Mh3.b(arrayList4);
                        accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(zB3 ? 1 : arrayList4.size(), zB3 ? arrayList4.size() : 1, false, 0));
                    }
                }
                AbstractC9355yo2.m(Mh3.c(c6477o46.i(), C7548s42.g));
                C6477o42 c6477o42J3 = c6477o46.j();
                if (c6477o42J3 != null && Mh3.c(c6477o42J3.i(), C7548s42.e) != null && ((c6284nM = (C6284nM) Mh3.c(c6477o42J3.i(), C7548s42.f)) == null || (c6284nM.a >= 0 && c6284nM.b >= 0))) {
                    if (c6477o46.i().O.containsKey(C7548s42.A)) {
                        ArrayList arrayList5 = new ArrayList();
                        List listH3 = C6477o42.h(c6477o42J3, true, 4);
                        int size9 = listH3.size();
                        int i29 = 0;
                        int i30 = 0;
                        while (i29 < size9) {
                            C6477o42 c6477o48 = (C6477o42) listH3.get(i29);
                            if (c6477o48.i().O.containsKey(C7548s42.A)) {
                                arrayList5.add(c6477o48);
                                if (c6477o48.c.t() < c6477o46.c.t()) {
                                    i3 = 1;
                                    i30++;
                                } else {
                                    i3 = 1;
                                }
                            } else {
                                i3 = 1;
                            }
                            i29 += i3;
                        }
                        if (!arrayList5.isEmpty()) {
                            boolean zB4 = Mh3.b(arrayList5);
                            int i31 = zB4 ? 0 : i30;
                            int i32 = zB4 ? i30 : 0;
                            Object obj24 = c6477o46.i().O.get(C7548s42.A);
                            Object obj25 = obj24;
                            if (obj24 == null) {
                                obj25 = Boolean.FALSE;
                            }
                            accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i31, 1, i32, 1, false, ((Boolean) obj25).booleanValue()));
                        }
                    }
                }
                K02 k02 = (K02) Mh3.c(c5137j45, C7548s42.o);
                I0 i33 = (I0) Mh3.c(c5137j45, AbstractC4871i42.d);
                if (k02 != null && i33 != null) {
                    if (!((Mh3.c(c6477o46.i(), C7548s42.f) == null && Mh3.c(c6477o46.i(), C7548s42.e) == null) ? false : true)) {
                        c2979b2.g("android.widget.HorizontalScrollView");
                    }
                    if (((Number) k02.b.a()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (V93.h(c6477o46)) {
                        if (C0106Ba.y(k02)) {
                            c2979b2.a(V0.e);
                            c2979b2.a(!V93.i(c6477o46) ? V0.j : V0.h);
                        }
                        if (C0106Ba.x(k02)) {
                            c2979b2.a(V0.f);
                            c2979b2.a(!V93.i(c6477o46) ? V0.h : V0.j);
                        }
                    }
                }
                K02 k03 = (K02) Mh3.c(c5137j45, C7548s42.p);
                if (k03 != null && i33 != null) {
                    if (!((Mh3.c(c6477o46.i(), C7548s42.f) == null && Mh3.c(c6477o46.i(), C7548s42.e) == null) ? false : true)) {
                        c2979b2.g("android.widget.ScrollView");
                    }
                    if (((Number) k03.b.a()).floatValue() > 0.0f) {
                        accessibilityNodeInfo2.setScrollable(true);
                    }
                    if (V93.h(c6477o46)) {
                        if (C0106Ba.y(k03)) {
                            c2979b2.a(V0.e);
                            c2979b2.a(V0.i);
                        }
                        if (C0106Ba.x(k03)) {
                            c2979b2.a(V0.f);
                            c2979b2.a(V0.g);
                        }
                    }
                }
                if (i27 >= 29) {
                    AbstractC8215ua.a(c2979b2, c6477o46);
                }
                CharSequence charSequence = (CharSequence) Mh3.c(c6477o46.l(), C7548s42.d);
                if (i27 >= 28) {
                    accessibilityNodeInfo2.setPaneTitle(charSequence);
                } else {
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                }
                if (V93.h(c6477o46)) {
                    I0 i34 = (I0) Mh3.c(c6477o46.l(), AbstractC4871i42.r);
                    if (i34 != null) {
                        c2979b2.a(new V0(262144, i34.a));
                    }
                    I0 i35 = (I0) Mh3.c(c6477o46.l(), AbstractC4871i42.s);
                    if (i35 != null) {
                        c2979b2.a(new V0(524288, i35.a));
                    }
                    I0 i36 = (I0) Mh3.c(c6477o46.l(), AbstractC4871i42.t);
                    if (i36 != null) {
                        c2979b2.a(new V0(1048576, i36.a));
                    }
                    C5137j42 c5137j42L = c6477o46.l();
                    C8352v42 c8352v49 = AbstractC4871i42.v;
                    if (c5137j42L.d(c8352v49)) {
                        List list7 = (List) c6477o46.l().e(c8352v49);
                        int size10 = list7.size();
                        C1391Nj1 c1391Nj1 = C0106Ba.N;
                        if (size10 >= c1391Nj1.b) {
                            throw new IllegalStateException(AbstractC3708dj.l(new StringBuilder("Can't have more than "), c1391Nj1.b, " custom actions for one widget"));
                        }
                        C8263uj2 c8263uj2 = new C8263uj2(0);
                        C2431Xj1 c2431Xj1 = AbstractC9090xp1.a;
                        C2431Xj1 c2431Xj2 = new C2431Xj1();
                        C8263uj2 c8263uj3 = c0106Ba.t;
                        i2 = i;
                        if (c8263uj3.c(i2)) {
                            C1391Nj1 c1391Nj2 = new C1391Nj1();
                            int[] iArr = c1391Nj1.a;
                            int i37 = c1391Nj1.b;
                            for (int i38 = 0; i38 < i37; i38++) {
                                c1391Nj2.a(iArr[i38]);
                            }
                            ArrayList arrayList6 = new ArrayList();
                            if (list7.size() > 0) {
                                AbstractC9355yo2.m(list7.get(0));
                                throw null;
                            }
                            if (arrayList6.size() > 0) {
                                AbstractC9355yo2.m(arrayList6.get(0));
                                c1391Nj2.c(0);
                                throw null;
                            }
                        } else if (list7.size() > 0) {
                            AbstractC9355yo2.m(list7.get(0));
                            c1391Nj1.c(0);
                            throw null;
                        }
                        c0106Ba.s.f(i2, c8263uj2);
                        c8263uj3.f(i2, c2431Xj2);
                    } else {
                        i2 = i;
                    }
                } else {
                    i2 = i;
                }
                boolean zU = c0106Ba.u(c6477o46);
                if (Build.VERSION.SDK_INT >= 28) {
                    accessibilityNodeInfo2.setScreenReaderFocusable(zU);
                } else {
                    Bundle extras2 = accessibilityNodeInfo2.getExtras();
                    if (extras2 != null) {
                        extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (zU ? 1 : 0) | (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                    }
                }
                int iE = c0106Ba.C.e(i2);
                if (iE != -1) {
                    AbstractC1465Oc abstractC1465OcG2 = AbstractC9167y63.g(c6608oa.getAndroidViewsHandler$ui_release(), iE);
                    if (abstractC1465OcG2 != null) {
                        accessibilityNodeInfo2.setTraversalBefore(abstractC1465OcG2);
                        c6608oa2 = c6608oa;
                    } else {
                        c6608oa2 = c6608oa;
                        accessibilityNodeInfo2.setTraversalBefore(c6608oa2, iE);
                    }
                    c0106Ba.e(i2, c2979b2, c0106Ba.E, null);
                } else {
                    c6608oa2 = c6608oa;
                }
                int iE2 = c0106Ba.D.e(i2);
                if (iE2 != -1 && (abstractC1465OcG = AbstractC9167y63.g(c6608oa2.getAndroidViewsHandler$ui_release(), iE2)) != null) {
                    accessibilityNodeInfo2.setTraversalAfter(abstractC1465OcG);
                    c0106Ba.e(i2, c2979b2, c0106Ba.F, null);
                }
                c2979b3 = c2979b2;
            }
        }
        if (c0106Ba.p && i2 == c0106Ba.n) {
            c0106Ba.o = c2979b3;
        }
        return c2979b3;
    }

    @Override // defpackage.C3514d1
    public final C2979b1 c() {
        return b(this.b.n);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:108:0x01be  */
    /* JADX WARN: Code duplicated, block: B:296:0x0497  */
    /* JADX WARN: Code duplicated, block: B:298:0x049f  */
    /* JADX WARN: Code duplicated, block: B:303:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:304:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:307:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:310:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:313:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:321:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:323:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:325:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:326:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:328:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:330:0x0502  */
    /* JADX WARN: Code duplicated, block: B:331:0x0504  */
    /* JADX WARN: Code duplicated, block: B:334:0x0509  */
    /* JADX WARN: Code duplicated, block: B:407:0x0634  */
    /* JADX WARN: Code duplicated, block: B:412:0x0648  */
    /* JADX WARN: Code duplicated, block: B:419:0x065c  */
    /* JADX WARN: Code duplicated, block: B:421:0x0660  */
    /* JADX WARN: Code duplicated, block: B:423:0x066f  */
    /* JADX WARN: Code duplicated, block: B:425:0x0673  */
    /* JADX WARN: Code duplicated, block: B:463:0x0724 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:464:0x0726  */
    /* JADX WARN: Code duplicated, block: B:465:0x0728  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x015f -> B:83:0x0160). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:83:0x0160
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:127)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:75)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:115)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:117)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // defpackage.C3514d1
    public final boolean d(int r20, int r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instruction units count: 2002
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8483va.d(int, int, android.os.Bundle):boolean");
    }
}
