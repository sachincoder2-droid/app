package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0106Ba extends L0 {
    public static final C1391Nj1 N;
    public C1495Oj1 A;
    public final C1599Pj1 B;
    public final C1287Mj1 C;
    public final C1287Mj1 D;
    public final String E;
    public final String F;
    public final C2231Vl1 G;
    public final C1495Oj1 H;
    public C6745p42 I;
    public boolean J;
    public final Z9 K;
    public final ArrayList L;
    public final C9555za M;
    public final C6608oa d;
    public int e = Integer.MIN_VALUE;
    public final C9555za f = new C9555za(this, 0);
    public final AccessibilityManager g;
    public long h;
    public final AccessibilityManagerAccessibilityStateChangeListenerC7144qa i;
    public final AccessibilityManagerTouchExplorationStateChangeListenerC7411ra j;
    public List k;
    public final Handler l;
    public final C8483va m;
    public int n;
    public C2979b1 o;
    public boolean p;
    public final C1495Oj1 q;
    public final C1495Oj1 r;
    public final C8263uj2 s;
    public final C8263uj2 t;
    public int u;
    public Integer v;
    public final C0346Di w;
    public final C2053Tt x;
    public boolean y;
    public C9019xa z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i = UB0.a;
        C1391Nj1 c1391Nj1 = new C1391Nj1(32);
        int i2 = c1391Nj1.b;
        if (i2 < 0) {
            StringBuilder sbH = AbstractC6079mb1.h("Index ", i2, " must be in 0..");
            sbH.append(c1391Nj1.b);
            throw new IndexOutOfBoundsException(sbH.toString());
        }
        int i3 = i2 + 32;
        c1391Nj1.b(i3);
        int[] iArr2 = c1391Nj1.a;
        int i4 = c1391Nj1.b;
        if (i2 != i4) {
            AbstractC0450Ei.l(i3, i2, i4, iArr2, iArr2);
        }
        AbstractC0450Ei.o(i2, 0, 12, iArr, iArr2);
        c1391Nj1.b += 32;
        N = c1391Nj1;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [qa] */
    /* JADX WARN: Type inference failed for: r2v4, types: [ra] */
    public C0106Ba(C6608oa c6608oa) {
        this.d = c6608oa;
        AccessibilityManager accessibilityManager = (AccessibilityManager) c6608oa.getContext().getSystemService("accessibility");
        this.g = accessibilityManager;
        this.h = 100L;
        this.i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: qa
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                C0106Ba c0106Ba = this.O;
                c0106Ba.k = z ? c0106Ba.g.getEnabledAccessibilityServiceList(-1) : Q50.O;
            }
        };
        this.j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: ra
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                C0106Ba c0106Ba = this.a;
                c0106Ba.k = c0106Ba.g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.l = new Handler(Looper.getMainLooper());
        this.m = new C8483va(this);
        this.n = Integer.MIN_VALUE;
        this.q = new C1495Oj1();
        this.r = new C1495Oj1();
        this.s = new C8263uj2(0);
        this.t = new C8263uj2(0);
        this.u = -1;
        this.w = new C0346Di(0);
        this.x = Og3.a(1, 0, 6);
        this.y = true;
        C1495Oj1 c1495Oj1 = VB0.a;
        this.A = c1495Oj1;
        this.B = new C1599Pj1();
        this.C = new C1287Mj1();
        this.D = new C1287Mj1();
        this.E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.G = new C2231Vl1(15);
        this.H = new C1495Oj1();
        this.I = new C6745p42(c6608oa.getSemanticsOwner().a(), c1495Oj1);
        c6608oa.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC7679sa(this, 0));
        int i = 1;
        this.K = new Z9(this, i);
        this.L = new ArrayList();
        this.M = new C9555za(this, i);
    }

    public static /* synthetic */ void D(C0106Ba c0106Ba, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        c0106Ba.C(i, i2, num, null);
    }

    public static CharSequence L(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                return charSequence.subSequence(0, i);
            }
        }
        return charSequence;
    }

    public static boolean p(C6477o42 c6477o42) {
        EnumC2767aC2 enumC2767aC2 = (EnumC2767aC2) Mh3.c(c6477o42.d, C7548s42.B);
        C8352v42 c8352v42 = C7548s42.s;
        C5137j42 c5137j42 = c6477o42.d;
        C6058mW1 c6058mW1 = (C6058mW1) Mh3.c(c5137j42, c8352v42);
        boolean z = enumC2767aC2 != null;
        Object obj = c5137j42.O.get(C7548s42.A);
        if (obj == null) {
            obj = null;
        }
        if (((Boolean) obj) != null) {
            return c6058mW1 != null ? C6058mW1.a(c6058mW1.a, 4) : false ? z : true;
        }
        return z;
    }

    public static C0950Jd r(C6477o42 c6477o42) {
        C0950Jd c0950Jd = (C0950Jd) Mh3.c(c6477o42.d, C7548s42.x);
        List list = (List) Mh3.c(c6477o42.d, C7548s42.u);
        return c0950Jd == null ? list != null ? (C0950Jd) AbstractC6552oM.K(list) : null : c0950Jd;
    }

    public static String s(C6477o42 c6477o42) {
        C0950Jd c0950Jd;
        if (c6477o42 == null) {
            return null;
        }
        C8352v42 c8352v42 = C7548s42.a;
        C5137j42 c5137j42 = c6477o42.d;
        if (c5137j42.O.containsKey(c8352v42)) {
            return Jh3.f((List) c5137j42.e(c8352v42), ",", null, 62);
        }
        C8352v42 c8352v43 = C7548s42.x;
        LinkedHashMap linkedHashMap = c5137j42.O;
        if (linkedHashMap.containsKey(c8352v43)) {
            C0950Jd c0950Jd2 = (C0950Jd) Mh3.c(c5137j42, c8352v43);
            if (c0950Jd2 != null) {
                return c0950Jd2.O;
            }
            return null;
        }
        Object obj = linkedHashMap.get(C7548s42.u);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        if (list == null || (c0950Jd = (C0950Jd) AbstractC6552oM.K(list)) == null) {
            return null;
        }
        return c0950Jd.O;
    }

    public static final boolean w(K02 k02, float f) {
        InterfaceC0035Ai0 interfaceC0035Ai0 = k02.a;
        return (f < 0.0f && ((Number) interfaceC0035Ai0.a()).floatValue() > 0.0f) || (f > 0.0f && ((Number) interfaceC0035Ai0.a()).floatValue() < ((Number) k02.b.a()).floatValue());
    }

    public static final boolean x(K02 k02) {
        InterfaceC0035Ai0 interfaceC0035Ai0 = k02.a;
        float fFloatValue = ((Number) interfaceC0035Ai0.a()).floatValue();
        boolean z = k02.c;
        return (fFloatValue > 0.0f && !z) || (((Number) interfaceC0035Ai0.a()).floatValue() < ((Number) k02.b.a()).floatValue() && z);
    }

    public static final boolean y(K02 k02) {
        InterfaceC0035Ai0 interfaceC0035Ai0 = k02.a;
        float fFloatValue = ((Number) interfaceC0035Ai0.a()).floatValue();
        float fFloatValue2 = ((Number) k02.b.a()).floatValue();
        boolean z = k02.c;
        return (fFloatValue < fFloatValue2 && !z) || (((Number) interfaceC0035Ai0.a()).floatValue() > 0.0f && z);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x008a A[LOOP:1: B:16:0x004d->B:29:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x008c A[EDGE_INSN: B:43:0x008c->B:30:0x008c BREAK  A[LOOP:1: B:16:0x004d->B:29:0x008a], SYNTHETIC] */
    public final void A(C6477o42 c6477o42, C6745p42 c6745p42) {
        int[] iArr = AbstractC3300cC0.a;
        C1599Pj1 c1599Pj1 = new C1599Pj1();
        List listH = C6477o42.h(c6477o42, true, 4);
        int size = listH.size();
        int i = 0;
        while (true) {
            HI0 hi0 = c6477o42.c;
            if (i >= size) {
                C1599Pj1 c1599Pj2 = c6745p42.b;
                int[] iArr2 = c1599Pj2.b;
                long[] jArr = c1599Pj2.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i2 != length) {
                                break;
                                break;
                            }
                            i2++;
                        } else {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j & 255) < 128 && !c1599Pj1.c(iArr2[(i2 << 3) + i4])) {
                                    v(hi0);
                                    return;
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            } else if (i2 != length) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                    }
                }
                List listH2 = C6477o42.h(c6477o42, true, 4);
                int size2 = listH2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    C6477o42 c6477o43 = (C6477o42) listH2.get(i5);
                    if (o().b(c6477o43.g)) {
                        A(c6477o43, (C6745p42) this.H.f(c6477o43.g));
                    }
                }
                return;
            }
            C6477o42 c6477o44 = (C6477o42) listH.get(i);
            if (o().b(c6477o44.g)) {
                C1599Pj1 c1599Pj3 = c6745p42.b;
                int i6 = c6477o44.g;
                if (!c1599Pj3.c(i6)) {
                    v(hi0);
                    return;
                }
                c1599Pj1.a(i6);
            }
            i++;
        }
    }

    public final boolean B(AccessibilityEvent accessibilityEvent) {
        if (!t()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.p = true;
        }
        try {
            return ((Boolean) this.f.k(accessibilityEvent)).booleanValue();
        } finally {
            this.p = false;
        }
    }

    public final boolean C(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !t()) {
            return false;
        }
        AccessibilityEvent accessibilityEventJ = j(i, i2);
        if (num != null) {
            accessibilityEventJ.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventJ.setContentDescription(Jh3.f(list, ",", null, 62));
        }
        Trace.beginSection("sendEvent");
        try {
            return B(accessibilityEventJ);
        } finally {
            Trace.endSection();
        }
    }

    public final void E(int i, String str, int i2) {
        AccessibilityEvent accessibilityEventJ = j(z(i), 32);
        accessibilityEventJ.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventJ.getText().add(str);
        }
        B(accessibilityEventJ);
    }

    public final void F(int i) {
        C9019xa c9019xa = this.z;
        if (c9019xa != null) {
            C6477o42 c6477o42 = (C6477o42) c9019xa.f;
            if (i != c6477o42.g) {
                return;
            }
            if (SystemClock.uptimeMillis() - c9019xa.b <= 1000) {
                AccessibilityEvent accessibilityEventJ = j(z(c6477o42.g), 131072);
                accessibilityEventJ.setFromIndex(c9019xa.d);
                accessibilityEventJ.setToIndex(c9019xa.e);
                accessibilityEventJ.setAction(c9019xa.a);
                accessibilityEventJ.setMovementGranularity(c9019xa.c);
                accessibilityEventJ.getText().add(s(c6477o42));
                B(accessibilityEventJ);
            }
        }
        this.z = null;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:109:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:117:0x02db A[LOOP:4: B:112:0x02ca->B:117:0x02db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02fd A[LOOP:5: B:120:0x02e5->B:125:0x02fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x031b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x0321  */
    /* JADX WARN: Code duplicated, block: B:133:0x0324 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x032b  */
    /* JADX WARN: Code duplicated, block: B:138:0x032f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x035c  */
    /* JADX WARN: Code duplicated, block: B:144:0x038b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x0395  */
    /* JADX WARN: Code duplicated, block: B:148:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:149:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:158:0x0438  */
    /* JADX WARN: Code duplicated, block: B:160:0x0443  */
    /* JADX WARN: Code duplicated, block: B:161:0x0445  */
    /* JADX WARN: Code duplicated, block: B:165:0x0457  */
    /* JADX WARN: Code duplicated, block: B:168:0x0468 A[LOOP:3: B:164:0x0455->B:168:0x0468, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:172:0x0472  */
    /* JADX WARN: Code duplicated, block: B:175:0x047f  */
    /* JADX WARN: Code duplicated, block: B:179:0x048e  */
    /* JADX WARN: Code duplicated, block: B:180:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:184:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:186:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:188:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:192:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:194:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:196:0x0500  */
    /* JADX WARN: Code duplicated, block: B:199:0x0507  */
    /* JADX WARN: Code duplicated, block: B:206:0x0534  */
    /* JADX WARN: Code duplicated, block: B:211:0x055b  */
    /* JADX WARN: Code duplicated, block: B:213:0x056d  */
    /* JADX WARN: Code duplicated, block: B:214:0x056f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0575  */
    /* JADX WARN: Code duplicated, block: B:220:0x0582  */
    /* JADX WARN: Code duplicated, block: B:222:0x0588 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x058b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:243:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:253:0x052a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0520 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x053c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x03e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x044d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:267:0x04a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x04e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x01af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x050c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0277 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0298 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x046b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0461 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x02e4 A[EDGE_INSN: B:282:0x02e4->B:119:0x02e4 BREAK  A[LOOP:4: B:112:0x02ca->B:117:0x02db], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x0302 A[EDGE_INSN: B:284:0x0302->B:126:0x0302 BREAK  A[LOOP:5: B:120:0x02e5->B:125:0x02fd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:48:0x010c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0123  */
    /* JADX WARN: Code duplicated, block: B:51:0x012b  */
    /* JADX WARN: Code duplicated, block: B:52:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0165  */
    /* JADX WARN: Code duplicated, block: B:60:0x019e  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:68:0x01be  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:81:0x020e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0213  */
    /* JADX WARN: Code duplicated, block: B:84:0x0216  */
    /* JADX WARN: Code duplicated, block: B:86:0x021b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0235  */
    /* JADX WARN: Code duplicated, block: B:91:0x0251  */
    /* JADX WARN: Code duplicated, block: B:92:0x026d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0289  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a0  */
    /* JADX WARN: Not found block with instruction: 0x02c7: MOVE (r0v18 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] */
    public final void G(C1495Oj1 c1495Oj1) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        int i2;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i3;
        int i4;
        int i5;
        int i6;
        R02 r02;
        boolean z;
        C8352v42 c8352v42;
        C8352v42 c8352v43;
        String str;
        int i7;
        ArrayList arrayList3;
        int[] iArr3;
        int i8;
        boolean zB;
        int i9;
        int i10;
        C8352v42 c8352v44;
        boolean zB2;
        HI0 hi0;
        LinkedHashMap linkedHashMap;
        Object obj;
        C6058mW1 c6058mW1;
        boolean zA;
        Object obj2;
        AccessibilityEvent accessibilityEventJ;
        List list;
        String strF;
        List list2;
        String strF2;
        C8352v42 c8352v45;
        String str2;
        int i11;
        C0950Jd c0950Jd;
        CharSequence charSequence;
        CharSequence charSequenceL;
        int length;
        int length2;
        int i12;
        int i13;
        int i14;
        boolean zContainsKey;
        boolean z2;
        boolean z3;
        AccessibilityEvent accessibilityEventK;
        int i15;
        C8352v42 c8352v46;
        boolean zB3;
        int i16;
        C0950Jd c0950Jd2;
        String str3;
        boolean zB4;
        int size;
        int i17;
        R02 r03;
        Object obj3;
        Object obj4;
        C8352v42 c8352v47;
        I0 i0;
        Object objC;
        I0 i1;
        boolean z4;
        List list3;
        List list4;
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        C1495Oj1 c1495Oj2 = c1495Oj1;
        ArrayList arrayList4 = this.L;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr4 = c1495Oj2.b;
        long[] jArr3 = c1495Oj2.a;
        int length3 = jArr3.length - 2;
        if (length3 < 0) {
            return;
        }
        int i18 = 0;
        while (true) {
            long j = jArr3[i18];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i19 = 8;
                int i20 = 8 - ((~(i18 - length3)) >>> 31);
                long j2 = j;
                int i21 = 0;
                while (i21 < i20) {
                    if ((j2 & 255) < 128) {
                        int i22 = iArr4[(i18 << 3) + i21];
                        C6745p42 c6745p42 = (C6745p42) this.H.f(i22);
                        if (c6745p42 == null) {
                            i2 = i21;
                            arrayList2 = arrayList5;
                            iArr2 = iArr4;
                            jArr2 = jArr3;
                            i3 = length3;
                            i4 = i19;
                            i5 = i20;
                        } else {
                            C7013q42 c7013q42 = (C7013q42) c1495Oj2.f(i22);
                            C6477o42 c6477o42 = c7013q42 != null ? c7013q42.a : null;
                            if (c6477o42 == null) {
                                Cf3.e("no value for specified key");
                                throw null;
                            }
                            C5137j42 c5137j42 = c6477o42.d;
                            Iterator it = c5137j42.iterator();
                            boolean z5 = false;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                C5137j42 c5137j43 = c6745p42.a;
                                if (!zHasNext) {
                                    i2 = i21;
                                    arrayList2 = arrayList5;
                                    iArr2 = iArr4;
                                    jArr2 = jArr3;
                                    i3 = length3;
                                    C6477o42 c6477o43 = c6477o42;
                                    int i23 = i22;
                                    i4 = i19;
                                    i5 = i20;
                                    if (!z5) {
                                        Iterator it2 = c5137j43.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z5 = false;
                                                break;
                                            }
                                            if (!c6477o43.i().O.containsKey((C8352v42) ((Map.Entry) it2.next()).getKey())) {
                                                z5 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (!z5) {
                                        break;
                                    }
                                    D(this, z(i23), 2048, 0, i4);
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it.next();
                                Object key = entry.getKey();
                                C6745p42 c6745p43 = c6745p42;
                                C8352v42 c8352v48 = C7548s42.o;
                                if (AbstractC2894ag3.b(key, c8352v48)) {
                                    i6 = i21;
                                } else {
                                    i6 = i21;
                                    if (!AbstractC2894ag3.b(entry.getKey(), C7548s42.p)) {
                                        z = false;
                                    }
                                    if (z || !AbstractC2894ag3.b(entry.getValue(), Mh3.c(c5137j43, (C8352v42) entry.getKey()))) {
                                        c8352v42 = (C8352v42) entry.getKey();
                                        c8352v43 = C7548s42.d;
                                        if (AbstractC2894ag3.b(c8352v42, c8352v43)) {
                                            str = (String) entry.getValue();
                                            if (c5137j43.O.containsKey(c8352v43)) {
                                                E(i22, str, 8);
                                                i7 = i20;
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                                c6745p43 = c6745p43;
                                                i6 = i6;
                                                c6477o42 = c6477o42;
                                                i22 = i22;
                                                i8 = 8;
                                            }
                                        } else {
                                            if (AbstractC2894ag3.b(c8352v42, C7548s42.b)) {
                                                zB = true;
                                            } else {
                                                zB = AbstractC2894ag3.b(c8352v42, C7548s42.B);
                                            }
                                            if (zB) {
                                                D(this, z(i22), 2048, 64, 8);
                                                D(this, z(i22), 2048, 0, 8);
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                                c6745p43 = c6745p43;
                                                i6 = i6;
                                                c6477o42 = c6477o42;
                                                i22 = i22;
                                                i8 = 8;
                                                i7 = i20;
                                            } else {
                                                i9 = i20;
                                                i10 = 8;
                                                if (AbstractC2894ag3.b(c8352v42, C7548s42.c)) {
                                                    D(this, z(i22), 2048, 64, 8);
                                                    D(this, z(i22), 2048, 0, 8);
                                                    arrayList3 = arrayList5;
                                                    iArr3 = iArr4;
                                                } else {
                                                    c8352v44 = C7548s42.A;
                                                    zB2 = AbstractC2894ag3.b(c8352v42, c8352v44);
                                                    hi0 = c6477o42.c;
                                                    arrayList3 = arrayList5;
                                                    linkedHashMap = c5137j42.O;
                                                    iArr3 = iArr4;
                                                    if (zB2) {
                                                        obj = linkedHashMap.get(C7548s42.s);
                                                        if (obj == null) {
                                                            obj = null;
                                                        }
                                                        c6058mW1 = (C6058mW1) obj;
                                                        if (c6058mW1 == null) {
                                                            zA = false;
                                                        } else {
                                                            zA = C6058mW1.a(c6058mW1.a, 4);
                                                        }
                                                        if (zA) {
                                                            obj2 = linkedHashMap.get(c8352v44);
                                                            if (obj2 == null) {
                                                                obj2 = null;
                                                            }
                                                            if (AbstractC2894ag3.b(obj2, Boolean.TRUE)) {
                                                                accessibilityEventJ = j(z(i22), 4);
                                                                C6477o42 c6477o44 = new C6477o42(c6477o42.a, true, hi0, c5137j42);
                                                                list = (List) Mh3.c(c6477o44.i(), C7548s42.a);
                                                                if (list != null) {
                                                                    strF = Jh3.f(list, ",", null, 62);
                                                                } else {
                                                                    strF = null;
                                                                }
                                                                list2 = (List) Mh3.c(c6477o44.i(), C7548s42.u);
                                                                if (list2 != null) {
                                                                    strF2 = Jh3.f(list2, ",", null, 62);
                                                                } else {
                                                                    strF2 = null;
                                                                }
                                                                if (strF != null) {
                                                                    accessibilityEventJ.setContentDescription(strF);
                                                                }
                                                                if (strF2 != null) {
                                                                    accessibilityEventJ.getText().add(strF2);
                                                                }
                                                                B(accessibilityEventJ);
                                                            } else {
                                                                i10 = 8;
                                                                D(this, z(i22), 2048, 0, 8);
                                                            }
                                                        } else {
                                                            i10 = 8;
                                                            D(this, z(i22), 2048, 64, 8);
                                                            D(this, z(i22), 2048, 0, 8);
                                                        }
                                                    } else if (AbstractC2894ag3.b(c8352v42, C7548s42.a)) {
                                                        C(z(i22), 2048, 4, (List) entry.getValue());
                                                    } else {
                                                        c8352v45 = C7548s42.x;
                                                        str2 = "";
                                                        if (AbstractC2894ag3.b(c8352v42, c8352v45)) {
                                                            if (linkedHashMap.containsKey(AbstractC4871i42.i)) {
                                                                c0950Jd = (C0950Jd) Mh3.c(c5137j43, c8352v45);
                                                                if (c0950Jd == null) {
                                                                    c0950Jd = "";
                                                                }
                                                                charSequence = (C0950Jd) Mh3.c(c5137j42, c8352v45);
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                charSequenceL = L(charSequence);
                                                                length = c0950Jd.length();
                                                                length2 = charSequence.length();
                                                                if (length > length2) {
                                                                    i12 = length2;
                                                                } else {
                                                                    i12 = length;
                                                                }
                                                                i13 = 0;
                                                                while (true) {
                                                                    jArr3 = jArr3;
                                                                    if (i13 >= i12) {
                                                                        length3 = length3;
                                                                        break;
                                                                    }
                                                                    length3 = length3;
                                                                    if (c0950Jd.charAt(i13) != charSequence.charAt(i13)) {
                                                                        break;
                                                                    }
                                                                    i13++;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                }
                                                                i14 = 0;
                                                                while (i14 < i12 - i13) {
                                                                    i15 = i12;
                                                                    if (c0950Jd.charAt((length - 1) - i14) != charSequence.charAt((length2 - 1) - i14)) {
                                                                        break;
                                                                    }
                                                                    i14++;
                                                                    i12 = i15;
                                                                }
                                                                int i24 = (length - i14) - i13;
                                                                int i25 = (length2 - i14) - i13;
                                                                C8352v42 c8352v49 = C7548s42.C;
                                                                LinkedHashMap linkedHashMap2 = c5137j43.O;
                                                                boolean zContainsKey2 = linkedHashMap2.containsKey(c8352v49);
                                                                boolean zContainsKey3 = linkedHashMap.containsKey(c8352v49);
                                                                zContainsKey = linkedHashMap2.containsKey(C7548s42.x);
                                                                if (zContainsKey || zContainsKey2 || !zContainsKey3) {
                                                                    z2 = false;
                                                                } else {
                                                                    z2 = true;
                                                                }
                                                                if (zContainsKey || !zContainsKey2 || zContainsKey3) {
                                                                    z3 = false;
                                                                } else {
                                                                    z3 = true;
                                                                }
                                                                if (!z2 || z3) {
                                                                    int iZ = z(i22);
                                                                    Integer numValueOf = Integer.valueOf(length2);
                                                                    i11 = 8;
                                                                    accessibilityEventK = k(iZ, 0, 0, numValueOf, charSequenceL);
                                                                } else {
                                                                    AccessibilityEvent accessibilityEventJ2 = j(z(i22), 16);
                                                                    accessibilityEventJ2.setFromIndex(i13);
                                                                    accessibilityEventJ2.setRemovedCount(i24);
                                                                    accessibilityEventJ2.setAddedCount(i25);
                                                                    accessibilityEventJ2.setBeforeText(c0950Jd);
                                                                    accessibilityEventJ2.getText().add(charSequenceL);
                                                                    accessibilityEventK = accessibilityEventJ2;
                                                                    i11 = 8;
                                                                }
                                                                accessibilityEventK.setClassName("android.widget.EditText");
                                                                B(accessibilityEventK);
                                                                if (z2 || z3) {
                                                                    long j3 = ((SA2) c5137j42.e(C7548s42.y)).a;
                                                                    accessibilityEventK.setFromIndex((int) (j3 >> 32));
                                                                    accessibilityEventK.setToIndex((int) (j3 & 4294967295L));
                                                                    B(accessibilityEventK);
                                                                }
                                                            } else {
                                                                i22 = i22;
                                                                jArr3 = jArr3;
                                                                length3 = length3;
                                                                c6745p43 = c6745p43;
                                                                i6 = i6;
                                                                i9 = i9;
                                                                i11 = 8;
                                                                D(this, z(i22), 2048, 2, 8);
                                                            }
                                                            i22 = i22;
                                                            c6745p43 = c6745p43;
                                                            i7 = i9;
                                                            i8 = i11;
                                                        } else {
                                                            c6477o42 = c6477o42;
                                                            i22 = i22;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            i6 = i6;
                                                            c8352v46 = C7548s42.y;
                                                            zB3 = AbstractC2894ag3.b(c8352v42, c8352v46);
                                                            i16 = c6477o42.g;
                                                            if (zB3) {
                                                                c0950Jd2 = (C0950Jd) Mh3.c(c5137j42, c8352v45);
                                                                if (c0950Jd2 != null && (str3 = c0950Jd2.O) != null) {
                                                                    str2 = str3;
                                                                }
                                                                SA2 sa2 = (SA2) c5137j42.e(c8352v46);
                                                                int iZ2 = z(i22);
                                                                long j4 = sa2.a;
                                                                c6745p43 = c6745p43;
                                                                i8 = 8;
                                                                B(k(iZ2, Integer.valueOf((int) (j4 >> 32)), Integer.valueOf((int) (j4 & 4294967295L)), Integer.valueOf(str2.length()), L(str2)));
                                                                F(i16);
                                                                i7 = i9;
                                                                i22 = i22;
                                                            } else {
                                                                i7 = i9;
                                                                c6745p43 = c6745p43;
                                                                i8 = 8;
                                                                if (AbstractC2894ag3.b(c8352v42, c8352v48)) {
                                                                    zB4 = true;
                                                                } else {
                                                                    zB4 = AbstractC2894ag3.b(c8352v42, C7548s42.p);
                                                                }
                                                                if (zB4) {
                                                                    v(hi0);
                                                                    size = arrayList4.size();
                                                                    i17 = 0;
                                                                    while (true) {
                                                                        if (i17 >= size) {
                                                                            r03 = null;
                                                                            break;
                                                                        } else {
                                                                            if (((R02) arrayList4.get(i17)).O == i22) {
                                                                                r03 = (R02) arrayList4.get(i17);
                                                                                break;
                                                                            }
                                                                            i17++;
                                                                        }
                                                                    }
                                                                    obj3 = linkedHashMap.get(c8352v48);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    r03.S = (K02) obj3;
                                                                    obj4 = linkedHashMap.get(C7548s42.p);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    r03.T = (K02) obj4;
                                                                    if (r03.P.contains(r03)) {
                                                                        this.d.getSnapshotObserver().a(r03, this.M, new D1(3, r03, this));
                                                                    }
                                                                } else if (AbstractC2894ag3.b(c8352v42, C7548s42.k)) {
                                                                    if (((Boolean) entry.getValue()).booleanValue()) {
                                                                        B(j(z(i16), 8));
                                                                    }
                                                                    D(this, z(i16), 2048, 0, 8);
                                                                } else {
                                                                    c8352v47 = AbstractC4871i42.v;
                                                                    if (AbstractC2894ag3.b(c8352v42, c8352v47)) {
                                                                        list3 = (List) c5137j42.e(c8352v47);
                                                                        list4 = (List) Mh3.c(c5137j43, c8352v47);
                                                                        if (list4 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            if (list3.size() > 0) {
                                                                                AbstractC9355yo2.m(list3.get(0));
                                                                                throw null;
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (list4.size() > 0) {
                                                                                AbstractC9355yo2.m(list4.get(0));
                                                                                throw null;
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                z5 = true;
                                                                            } else {
                                                                                z5 = false;
                                                                            }
                                                                        } else if (!list3.isEmpty()) {
                                                                            z5 = true;
                                                                            i20 = i7;
                                                                            i19 = 8;
                                                                            c6745p42 = c6745p43;
                                                                            i21 = i6;
                                                                            arrayList5 = arrayList3;
                                                                            jArr3 = jArr3;
                                                                            length3 = length3;
                                                                            i22 = i22;
                                                                            c6477o42 = c6477o42;
                                                                            iArr4 = iArr3;
                                                                        }
                                                                    } else {
                                                                        if (entry.getValue() instanceof I0) {
                                                                            i0 = (I0) entry.getValue();
                                                                            objC = Mh3.c(c5137j43, (C8352v42) entry.getKey());
                                                                            if (i0 != objC) {
                                                                                if (objC instanceof I0) {
                                                                                    i1 = (I0) objC;
                                                                                    if (AbstractC2894ag3.b(i0.a, i1.a)) {
                                                                                        InterfaceC0347Di0 interfaceC0347Di0 = i1.b;
                                                                                        InterfaceC0347Di0 interfaceC0347Di1 = i0.b;
                                                                                        z4 = (interfaceC0347Di1 == null || interfaceC0347Di0 == null) && (interfaceC0347Di1 == null || interfaceC0347Di0 != null);
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (z4) {
                                                                                z5 = false;
                                                                            }
                                                                        }
                                                                        z5 = true;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    c6477o42 = c6477o42;
                                                    i22 = i22;
                                                    jArr3 = jArr3;
                                                    length3 = length3;
                                                    c6745p43 = c6745p43;
                                                    i6 = i6;
                                                    i7 = i9;
                                                    i8 = 8;
                                                }
                                                i8 = i10;
                                                i7 = i9;
                                            }
                                        }
                                        i22 = i22;
                                        i20 = i7;
                                        c6477o42 = c6477o42;
                                        i19 = i8;
                                        c6745p42 = c6745p43;
                                        i21 = i6;
                                        arrayList5 = arrayList3;
                                        iArr4 = iArr3;
                                        jArr3 = jArr3;
                                        length3 = length3;
                                    }
                                    i7 = i20;
                                    arrayList3 = arrayList5;
                                    iArr3 = iArr4;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                    c6745p43 = c6745p43;
                                    i6 = i6;
                                    i8 = 8;
                                    c6477o42 = c6477o42;
                                    i22 = i22;
                                    i22 = i22;
                                    i20 = i7;
                                    c6477o42 = c6477o42;
                                    i19 = i8;
                                    c6745p42 = c6745p43;
                                    i21 = i6;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                }
                                int size2 = arrayList5.size();
                                int i26 = 0;
                                while (true) {
                                    if (i26 >= size2) {
                                        r02 = null;
                                        break;
                                    }
                                    int i27 = size2;
                                    if (((R02) arrayList5.get(i26)).O == i22) {
                                        r02 = (R02) arrayList5.get(i26);
                                        break;
                                    } else {
                                        i26++;
                                        size2 = i27;
                                    }
                                }
                                if (r02 != null) {
                                    z = false;
                                } else {
                                    r02 = new R02(i22, arrayList4);
                                    z = true;
                                }
                                arrayList4.add(r02);
                                if (z) {
                                    c8352v42 = (C8352v42) entry.getKey();
                                    c8352v43 = C7548s42.d;
                                    if (AbstractC2894ag3.b(c8352v42, c8352v43)) {
                                        str = (String) entry.getValue();
                                        if (c5137j43.O.containsKey(c8352v43)) {
                                            E(i22, str, 8);
                                            i7 = i20;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            c6745p43 = c6745p43;
                                            i6 = i6;
                                            c6477o42 = c6477o42;
                                            i22 = i22;
                                            i8 = 8;
                                        } else {
                                            i7 = i20;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            c6745p43 = c6745p43;
                                            i6 = i6;
                                            i8 = 8;
                                            c6477o42 = c6477o42;
                                            i22 = i22;
                                        }
                                    } else {
                                        if (AbstractC2894ag3.b(c8352v42, C7548s42.b)) {
                                            zB = true;
                                        } else {
                                            zB = AbstractC2894ag3.b(c8352v42, C7548s42.B);
                                        }
                                        if (zB) {
                                            D(this, z(i22), 2048, 64, 8);
                                            D(this, z(i22), 2048, 0, 8);
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            c6745p43 = c6745p43;
                                            i6 = i6;
                                            c6477o42 = c6477o42;
                                            i22 = i22;
                                            i8 = 8;
                                            i7 = i20;
                                        } else {
                                            i9 = i20;
                                            i10 = 8;
                                            if (AbstractC2894ag3.b(c8352v42, C7548s42.c)) {
                                                D(this, z(i22), 2048, 64, 8);
                                                D(this, z(i22), 2048, 0, 8);
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                            } else {
                                                c8352v44 = C7548s42.A;
                                                zB2 = AbstractC2894ag3.b(c8352v42, c8352v44);
                                                hi0 = c6477o42.c;
                                                arrayList3 = arrayList5;
                                                linkedHashMap = c5137j42.O;
                                                iArr3 = iArr4;
                                                if (zB2) {
                                                    obj = linkedHashMap.get(C7548s42.s);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    c6058mW1 = (C6058mW1) obj;
                                                    if (c6058mW1 == null) {
                                                        zA = false;
                                                    } else {
                                                        zA = C6058mW1.a(c6058mW1.a, 4);
                                                    }
                                                    if (zA) {
                                                        obj2 = linkedHashMap.get(c8352v44);
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                        }
                                                        if (AbstractC2894ag3.b(obj2, Boolean.TRUE)) {
                                                            accessibilityEventJ = j(z(i22), 4);
                                                            C6477o42 c6477o45 = new C6477o42(c6477o42.a, true, hi0, c5137j42);
                                                            list = (List) Mh3.c(c6477o45.i(), C7548s42.a);
                                                            if (list != null) {
                                                                strF = Jh3.f(list, ",", null, 62);
                                                            } else {
                                                                strF = null;
                                                            }
                                                            list2 = (List) Mh3.c(c6477o45.i(), C7548s42.u);
                                                            if (list2 != null) {
                                                                strF2 = Jh3.f(list2, ",", null, 62);
                                                            } else {
                                                                strF2 = null;
                                                            }
                                                            if (strF != null) {
                                                                accessibilityEventJ.setContentDescription(strF);
                                                            }
                                                            if (strF2 != null) {
                                                                accessibilityEventJ.getText().add(strF2);
                                                            }
                                                            B(accessibilityEventJ);
                                                        } else {
                                                            i10 = 8;
                                                            D(this, z(i22), 2048, 0, 8);
                                                        }
                                                    } else {
                                                        i10 = 8;
                                                        D(this, z(i22), 2048, 64, 8);
                                                        D(this, z(i22), 2048, 0, 8);
                                                    }
                                                } else if (AbstractC2894ag3.b(c8352v42, C7548s42.a)) {
                                                    C(z(i22), 2048, 4, (List) entry.getValue());
                                                } else {
                                                    c8352v45 = C7548s42.x;
                                                    str2 = "";
                                                    if (AbstractC2894ag3.b(c8352v42, c8352v45)) {
                                                        if (linkedHashMap.containsKey(AbstractC4871i42.i)) {
                                                            c0950Jd = (C0950Jd) Mh3.c(c5137j43, c8352v45);
                                                            if (c0950Jd == null) {
                                                                c0950Jd = "";
                                                            }
                                                            charSequence = (C0950Jd) Mh3.c(c5137j42, c8352v45);
                                                            if (charSequence == null) {
                                                                charSequence = "";
                                                            }
                                                            charSequenceL = L(charSequence);
                                                            length = c0950Jd.length();
                                                            length2 = charSequence.length();
                                                            if (length > length2) {
                                                                i12 = length2;
                                                            } else {
                                                                i12 = length;
                                                            }
                                                            i13 = 0;
                                                            while (true) {
                                                                jArr3 = jArr3;
                                                                if (i13 >= i12) {
                                                                    length3 = length3;
                                                                    break;
                                                                }
                                                                length3 = length3;
                                                                if (c0950Jd.charAt(i13) != charSequence.charAt(i13)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i13++;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                }
                                                            }
                                                            i14 = 0;
                                                            while (i14 < i12 - i13) {
                                                                i15 = i12;
                                                                if (c0950Jd.charAt((length - 1) - i14) != charSequence.charAt((length2 - 1) - i14)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i14++;
                                                                    i12 = i15;
                                                                }
                                                            }
                                                            int i28 = (length - i14) - i13;
                                                            int i29 = (length2 - i14) - i13;
                                                            C8352v42 c8352v410 = C7548s42.C;
                                                            LinkedHashMap linkedHashMap3 = c5137j43.O;
                                                            boolean zContainsKey4 = linkedHashMap3.containsKey(c8352v410);
                                                            boolean zContainsKey5 = linkedHashMap.containsKey(c8352v410);
                                                            zContainsKey = linkedHashMap3.containsKey(C7548s42.x);
                                                            if (zContainsKey) {
                                                                z2 = false;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            if (zContainsKey) {
                                                                z3 = false;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (z2) {
                                                                int iZ3 = z(i22);
                                                                Integer numValueOf2 = Integer.valueOf(length2);
                                                                i11 = 8;
                                                                accessibilityEventK = k(iZ3, 0, 0, numValueOf2, charSequenceL);
                                                            } else {
                                                                int iZ4 = z(i22);
                                                                Integer numValueOf3 = Integer.valueOf(length2);
                                                                i11 = 8;
                                                                accessibilityEventK = k(iZ4, 0, 0, numValueOf3, charSequenceL);
                                                            }
                                                            accessibilityEventK.setClassName("android.widget.EditText");
                                                            B(accessibilityEventK);
                                                            if (z2) {
                                                                long j5 = ((SA2) c5137j42.e(C7548s42.y)).a;
                                                                accessibilityEventK.setFromIndex((int) (j5 >> 32));
                                                                accessibilityEventK.setToIndex((int) (j5 & 4294967295L));
                                                                B(accessibilityEventK);
                                                            } else {
                                                                long j6 = ((SA2) c5137j42.e(C7548s42.y)).a;
                                                                accessibilityEventK.setFromIndex((int) (j6 >> 32));
                                                                accessibilityEventK.setToIndex((int) (j6 & 4294967295L));
                                                                B(accessibilityEventK);
                                                            }
                                                        } else {
                                                            i22 = i22;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            c6745p43 = c6745p43;
                                                            i6 = i6;
                                                            i9 = i9;
                                                            i11 = 8;
                                                            D(this, z(i22), 2048, 2, 8);
                                                        }
                                                        i22 = i22;
                                                        c6745p43 = c6745p43;
                                                        i7 = i9;
                                                        i8 = i11;
                                                    } else {
                                                        c6477o42 = c6477o42;
                                                        i22 = i22;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                        i6 = i6;
                                                        c8352v46 = C7548s42.y;
                                                        zB3 = AbstractC2894ag3.b(c8352v42, c8352v46);
                                                        i16 = c6477o42.g;
                                                        if (zB3) {
                                                            c0950Jd2 = (C0950Jd) Mh3.c(c5137j42, c8352v45);
                                                            if (c0950Jd2 != null) {
                                                                str2 = str3;
                                                            }
                                                            SA2 sa3 = (SA2) c5137j42.e(c8352v46);
                                                            int iZ5 = z(i22);
                                                            long j7 = sa3.a;
                                                            c6745p43 = c6745p43;
                                                            i8 = 8;
                                                            B(k(iZ5, Integer.valueOf((int) (j7 >> 32)), Integer.valueOf((int) (j7 & 4294967295L)), Integer.valueOf(str2.length()), L(str2)));
                                                            F(i16);
                                                            i7 = i9;
                                                            i22 = i22;
                                                        } else {
                                                            i7 = i9;
                                                            c6745p43 = c6745p43;
                                                            i8 = 8;
                                                            if (AbstractC2894ag3.b(c8352v42, c8352v48)) {
                                                                zB4 = true;
                                                            } else {
                                                                zB4 = AbstractC2894ag3.b(c8352v42, C7548s42.p);
                                                            }
                                                            if (zB4) {
                                                                v(hi0);
                                                                size = arrayList4.size();
                                                                i17 = 0;
                                                                while (true) {
                                                                    if (i17 >= size) {
                                                                        r03 = null;
                                                                        break;
                                                                    } else {
                                                                        if (((R02) arrayList4.get(i17)).O == i22) {
                                                                            r03 = (R02) arrayList4.get(i17);
                                                                            break;
                                                                        }
                                                                        i17++;
                                                                    }
                                                                }
                                                                obj3 = linkedHashMap.get(c8352v48);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                r03.S = (K02) obj3;
                                                                obj4 = linkedHashMap.get(C7548s42.p);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                r03.T = (K02) obj4;
                                                                if (r03.P.contains(r03)) {
                                                                    this.d.getSnapshotObserver().a(r03, this.M, new D1(3, r03, this));
                                                                }
                                                            } else if (AbstractC2894ag3.b(c8352v42, C7548s42.k)) {
                                                                if (((Boolean) entry.getValue()).booleanValue()) {
                                                                    B(j(z(i16), 8));
                                                                }
                                                                D(this, z(i16), 2048, 0, 8);
                                                            } else {
                                                                c8352v47 = AbstractC4871i42.v;
                                                                if (AbstractC2894ag3.b(c8352v42, c8352v47)) {
                                                                    list3 = (List) c5137j42.e(c8352v47);
                                                                    list4 = (List) Mh3.c(c5137j43, c8352v47);
                                                                    if (list4 != null) {
                                                                        linkedHashSet = new LinkedHashSet();
                                                                        if (list3.size() > 0) {
                                                                            AbstractC9355yo2.m(list3.get(0));
                                                                            throw null;
                                                                        }
                                                                        linkedHashSet2 = new LinkedHashSet();
                                                                        if (list4.size() > 0) {
                                                                            AbstractC9355yo2.m(list4.get(0));
                                                                            throw null;
                                                                        }
                                                                        if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                        }
                                                                        z5 = true;
                                                                    } else if (!list3.isEmpty()) {
                                                                        z5 = true;
                                                                        i20 = i7;
                                                                        i19 = 8;
                                                                        c6745p42 = c6745p43;
                                                                        i21 = i6;
                                                                        arrayList5 = arrayList3;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                        i22 = i22;
                                                                        c6477o42 = c6477o42;
                                                                        iArr4 = iArr3;
                                                                    }
                                                                } else {
                                                                    if (entry.getValue() instanceof I0) {
                                                                        i0 = (I0) entry.getValue();
                                                                        objC = Mh3.c(c5137j43, (C8352v42) entry.getKey());
                                                                        if (i0 != objC) {
                                                                            if (objC instanceof I0) {
                                                                                i1 = (I0) objC;
                                                                                if (AbstractC2894ag3.b(i0.a, i1.a)) {
                                                                                    InterfaceC0347Di0 interfaceC0347Di2 = i1.b;
                                                                                    InterfaceC0347Di0 interfaceC0347Di3 = i0.b;
                                                                                    if (interfaceC0347Di3 == null) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (z4) {
                                                                            z5 = false;
                                                                        }
                                                                    }
                                                                    z5 = true;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c6477o42 = c6477o42;
                                                i22 = i22;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                                c6745p43 = c6745p43;
                                                i6 = i6;
                                                i7 = i9;
                                                i8 = 8;
                                            }
                                            i8 = i10;
                                            i7 = i9;
                                        }
                                    }
                                    i22 = i22;
                                    i20 = i7;
                                    c6477o42 = c6477o42;
                                    i19 = i8;
                                    c6745p42 = c6745p43;
                                    i21 = i6;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                } else {
                                    c8352v42 = (C8352v42) entry.getKey();
                                    c8352v43 = C7548s42.d;
                                    if (AbstractC2894ag3.b(c8352v42, c8352v43)) {
                                        str = (String) entry.getValue();
                                        if (c5137j43.O.containsKey(c8352v43)) {
                                            E(i22, str, 8);
                                            i7 = i20;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            c6745p43 = c6745p43;
                                            i6 = i6;
                                            c6477o42 = c6477o42;
                                            i22 = i22;
                                            i8 = 8;
                                        } else {
                                            i7 = i20;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            c6745p43 = c6745p43;
                                            i6 = i6;
                                            i8 = 8;
                                            c6477o42 = c6477o42;
                                            i22 = i22;
                                        }
                                    } else {
                                        if (AbstractC2894ag3.b(c8352v42, C7548s42.b)) {
                                            zB = true;
                                        } else {
                                            zB = AbstractC2894ag3.b(c8352v42, C7548s42.B);
                                        }
                                        if (zB) {
                                            D(this, z(i22), 2048, 64, 8);
                                            D(this, z(i22), 2048, 0, 8);
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr3;
                                            length3 = length3;
                                            c6745p43 = c6745p43;
                                            i6 = i6;
                                            c6477o42 = c6477o42;
                                            i22 = i22;
                                            i8 = 8;
                                            i7 = i20;
                                        } else {
                                            i9 = i20;
                                            i10 = 8;
                                            if (AbstractC2894ag3.b(c8352v42, C7548s42.c)) {
                                                D(this, z(i22), 2048, 64, 8);
                                                D(this, z(i22), 2048, 0, 8);
                                                arrayList3 = arrayList5;
                                                iArr3 = iArr4;
                                            } else {
                                                c8352v44 = C7548s42.A;
                                                zB2 = AbstractC2894ag3.b(c8352v42, c8352v44);
                                                hi0 = c6477o42.c;
                                                arrayList3 = arrayList5;
                                                linkedHashMap = c5137j42.O;
                                                iArr3 = iArr4;
                                                if (zB2) {
                                                    obj = linkedHashMap.get(C7548s42.s);
                                                    if (obj == null) {
                                                        obj = null;
                                                    }
                                                    c6058mW1 = (C6058mW1) obj;
                                                    if (c6058mW1 == null) {
                                                        zA = false;
                                                    } else {
                                                        zA = C6058mW1.a(c6058mW1.a, 4);
                                                    }
                                                    if (zA) {
                                                        obj2 = linkedHashMap.get(c8352v44);
                                                        if (obj2 == null) {
                                                            obj2 = null;
                                                        }
                                                        if (AbstractC2894ag3.b(obj2, Boolean.TRUE)) {
                                                            accessibilityEventJ = j(z(i22), 4);
                                                            C6477o42 c6477o46 = new C6477o42(c6477o42.a, true, hi0, c5137j42);
                                                            list = (List) Mh3.c(c6477o46.i(), C7548s42.a);
                                                            if (list != null) {
                                                                strF = Jh3.f(list, ",", null, 62);
                                                            } else {
                                                                strF = null;
                                                            }
                                                            list2 = (List) Mh3.c(c6477o46.i(), C7548s42.u);
                                                            if (list2 != null) {
                                                                strF2 = Jh3.f(list2, ",", null, 62);
                                                            } else {
                                                                strF2 = null;
                                                            }
                                                            if (strF != null) {
                                                                accessibilityEventJ.setContentDescription(strF);
                                                            }
                                                            if (strF2 != null) {
                                                                accessibilityEventJ.getText().add(strF2);
                                                            }
                                                            B(accessibilityEventJ);
                                                        } else {
                                                            i10 = 8;
                                                            D(this, z(i22), 2048, 0, 8);
                                                        }
                                                    } else {
                                                        i10 = 8;
                                                        D(this, z(i22), 2048, 64, 8);
                                                        D(this, z(i22), 2048, 0, 8);
                                                    }
                                                } else if (AbstractC2894ag3.b(c8352v42, C7548s42.a)) {
                                                    C(z(i22), 2048, 4, (List) entry.getValue());
                                                } else {
                                                    c8352v45 = C7548s42.x;
                                                    str2 = "";
                                                    if (AbstractC2894ag3.b(c8352v42, c8352v45)) {
                                                        if (linkedHashMap.containsKey(AbstractC4871i42.i)) {
                                                            c0950Jd = (C0950Jd) Mh3.c(c5137j43, c8352v45);
                                                            if (c0950Jd == null) {
                                                                c0950Jd = "";
                                                            }
                                                            charSequence = (C0950Jd) Mh3.c(c5137j42, c8352v45);
                                                            if (charSequence == null) {
                                                                charSequence = "";
                                                            }
                                                            charSequenceL = L(charSequence);
                                                            length = c0950Jd.length();
                                                            length2 = charSequence.length();
                                                            if (length > length2) {
                                                                i12 = length2;
                                                            } else {
                                                                i12 = length;
                                                            }
                                                            i13 = 0;
                                                            while (true) {
                                                                jArr3 = jArr3;
                                                                if (i13 >= i12) {
                                                                    length3 = length3;
                                                                    break;
                                                                }
                                                                length3 = length3;
                                                                if (c0950Jd.charAt(i13) != charSequence.charAt(i13)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i13++;
                                                                    jArr3 = jArr3;
                                                                    length3 = length3;
                                                                }
                                                            }
                                                            i14 = 0;
                                                            while (i14 < i12 - i13) {
                                                                i15 = i12;
                                                                if (c0950Jd.charAt((length - 1) - i14) != charSequence.charAt((length2 - 1) - i14)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i14++;
                                                                    i12 = i15;
                                                                }
                                                            }
                                                            int i210 = (length - i14) - i13;
                                                            int i211 = (length2 - i14) - i13;
                                                            C8352v42 c8352v411 = C7548s42.C;
                                                            LinkedHashMap linkedHashMap4 = c5137j43.O;
                                                            boolean zContainsKey6 = linkedHashMap4.containsKey(c8352v411);
                                                            boolean zContainsKey7 = linkedHashMap.containsKey(c8352v411);
                                                            zContainsKey = linkedHashMap4.containsKey(C7548s42.x);
                                                            if (zContainsKey) {
                                                                z2 = false;
                                                            } else {
                                                                z2 = false;
                                                            }
                                                            if (zContainsKey) {
                                                                z3 = false;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (z2) {
                                                                int iZ6 = z(i22);
                                                                Integer numValueOf4 = Integer.valueOf(length2);
                                                                i11 = 8;
                                                                accessibilityEventK = k(iZ6, 0, 0, numValueOf4, charSequenceL);
                                                            } else {
                                                                int iZ7 = z(i22);
                                                                Integer numValueOf5 = Integer.valueOf(length2);
                                                                i11 = 8;
                                                                accessibilityEventK = k(iZ7, 0, 0, numValueOf5, charSequenceL);
                                                            }
                                                            accessibilityEventK.setClassName("android.widget.EditText");
                                                            B(accessibilityEventK);
                                                            if (z2) {
                                                                long j8 = ((SA2) c5137j42.e(C7548s42.y)).a;
                                                                accessibilityEventK.setFromIndex((int) (j8 >> 32));
                                                                accessibilityEventK.setToIndex((int) (j8 & 4294967295L));
                                                                B(accessibilityEventK);
                                                            } else {
                                                                long j9 = ((SA2) c5137j42.e(C7548s42.y)).a;
                                                                accessibilityEventK.setFromIndex((int) (j9 >> 32));
                                                                accessibilityEventK.setToIndex((int) (j9 & 4294967295L));
                                                                B(accessibilityEventK);
                                                            }
                                                        } else {
                                                            i22 = i22;
                                                            jArr3 = jArr3;
                                                            length3 = length3;
                                                            c6745p43 = c6745p43;
                                                            i6 = i6;
                                                            i9 = i9;
                                                            i11 = 8;
                                                            D(this, z(i22), 2048, 2, 8);
                                                        }
                                                        i22 = i22;
                                                        c6745p43 = c6745p43;
                                                        i7 = i9;
                                                        i8 = i11;
                                                    } else {
                                                        c6477o42 = c6477o42;
                                                        i22 = i22;
                                                        jArr3 = jArr3;
                                                        length3 = length3;
                                                        i6 = i6;
                                                        c8352v46 = C7548s42.y;
                                                        zB3 = AbstractC2894ag3.b(c8352v42, c8352v46);
                                                        i16 = c6477o42.g;
                                                        if (zB3) {
                                                            c0950Jd2 = (C0950Jd) Mh3.c(c5137j42, c8352v45);
                                                            if (c0950Jd2 != null) {
                                                                str2 = str3;
                                                            }
                                                            SA2 sa4 = (SA2) c5137j42.e(c8352v46);
                                                            int iZ8 = z(i22);
                                                            long j10 = sa4.a;
                                                            c6745p43 = c6745p43;
                                                            i8 = 8;
                                                            B(k(iZ8, Integer.valueOf((int) (j10 >> 32)), Integer.valueOf((int) (j10 & 4294967295L)), Integer.valueOf(str2.length()), L(str2)));
                                                            F(i16);
                                                            i7 = i9;
                                                            i22 = i22;
                                                        } else {
                                                            i7 = i9;
                                                            c6745p43 = c6745p43;
                                                            i8 = 8;
                                                            if (AbstractC2894ag3.b(c8352v42, c8352v48)) {
                                                                zB4 = true;
                                                            } else {
                                                                zB4 = AbstractC2894ag3.b(c8352v42, C7548s42.p);
                                                            }
                                                            if (zB4) {
                                                                v(hi0);
                                                                size = arrayList4.size();
                                                                i17 = 0;
                                                                while (true) {
                                                                    if (i17 >= size) {
                                                                        r03 = null;
                                                                        break;
                                                                    } else {
                                                                        if (((R02) arrayList4.get(i17)).O == i22) {
                                                                            r03 = (R02) arrayList4.get(i17);
                                                                            break;
                                                                        }
                                                                        i17++;
                                                                    }
                                                                }
                                                                obj3 = linkedHashMap.get(c8352v48);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                r03.S = (K02) obj3;
                                                                obj4 = linkedHashMap.get(C7548s42.p);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                r03.T = (K02) obj4;
                                                                if (r03.P.contains(r03)) {
                                                                    this.d.getSnapshotObserver().a(r03, this.M, new D1(3, r03, this));
                                                                }
                                                            } else if (AbstractC2894ag3.b(c8352v42, C7548s42.k)) {
                                                                if (((Boolean) entry.getValue()).booleanValue()) {
                                                                    B(j(z(i16), 8));
                                                                }
                                                                D(this, z(i16), 2048, 0, 8);
                                                            } else {
                                                                c8352v47 = AbstractC4871i42.v;
                                                                if (AbstractC2894ag3.b(c8352v42, c8352v47)) {
                                                                    list3 = (List) c5137j42.e(c8352v47);
                                                                    list4 = (List) Mh3.c(c5137j43, c8352v47);
                                                                    if (list4 != null) {
                                                                        linkedHashSet = new LinkedHashSet();
                                                                        if (list3.size() > 0) {
                                                                            AbstractC9355yo2.m(list3.get(0));
                                                                            throw null;
                                                                        }
                                                                        linkedHashSet2 = new LinkedHashSet();
                                                                        if (list4.size() > 0) {
                                                                            AbstractC9355yo2.m(list4.get(0));
                                                                            throw null;
                                                                        }
                                                                        if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                        }
                                                                        z5 = true;
                                                                    } else if (!list3.isEmpty()) {
                                                                        z5 = true;
                                                                        i20 = i7;
                                                                        i19 = 8;
                                                                        c6745p42 = c6745p43;
                                                                        i21 = i6;
                                                                        arrayList5 = arrayList3;
                                                                        jArr3 = jArr3;
                                                                        length3 = length3;
                                                                        i22 = i22;
                                                                        c6477o42 = c6477o42;
                                                                        iArr4 = iArr3;
                                                                    }
                                                                } else {
                                                                    if (entry.getValue() instanceof I0) {
                                                                        i0 = (I0) entry.getValue();
                                                                        objC = Mh3.c(c5137j43, (C8352v42) entry.getKey());
                                                                        if (i0 != objC) {
                                                                            if (objC instanceof I0) {
                                                                                i1 = (I0) objC;
                                                                                if (AbstractC2894ag3.b(i0.a, i1.a)) {
                                                                                    InterfaceC0347Di0 interfaceC0347Di4 = i1.b;
                                                                                    InterfaceC0347Di0 interfaceC0347Di5 = i0.b;
                                                                                    if (interfaceC0347Di5 == null) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (z4) {
                                                                            z5 = false;
                                                                        }
                                                                    }
                                                                    z5 = true;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                c6477o42 = c6477o42;
                                                i22 = i22;
                                                jArr3 = jArr3;
                                                length3 = length3;
                                                c6745p43 = c6745p43;
                                                i6 = i6;
                                                i7 = i9;
                                                i8 = 8;
                                            }
                                            i8 = i10;
                                            i7 = i9;
                                        }
                                    }
                                    i22 = i22;
                                    i20 = i7;
                                    c6477o42 = c6477o42;
                                    i19 = i8;
                                    c6745p42 = c6745p43;
                                    i21 = i6;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr3 = jArr3;
                                    length3 = length3;
                                }
                            }
                        }
                    } else {
                        i2 = i21;
                        arrayList2 = arrayList5;
                        iArr2 = iArr4;
                        jArr2 = jArr3;
                        i3 = length3;
                        i4 = i19;
                        i5 = i20;
                    }
                    j2 >>= i4;
                    i21 = i2 + 1;
                    c1495Oj2 = c1495Oj1;
                    i20 = i5;
                    i19 = i4;
                    arrayList5 = arrayList2;
                    iArr4 = iArr2;
                    jArr3 = jArr2;
                    length3 = i3;
                }
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr3;
                int i30 = length3;
                if (i20 != i19) {
                    return;
                } else {
                    i = i30;
                }
            } else {
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr3;
                i = length3;
            }
            if (i18 == i) {
                return;
            }
            i18++;
            c1495Oj2 = c1495Oj1;
            length3 = i;
            arrayList5 = arrayList;
            iArr4 = iArr;
            jArr3 = jArr;
        }
    }

    public final void H(HI0 hi0, C1599Pj1 c1599Pj1) {
        C5137j42 c5137j42O;
        if (hi0.E() && !this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(hi0)) {
            HI0 hi1 = null;
            if (!hi0.k0.f(8)) {
                hi0 = hi0.s();
                while (true) {
                    if (hi0 == null) {
                        hi0 = null;
                        break;
                    } else if (hi0.k0.f(8)) {
                        break;
                    } else {
                        hi0 = hi0.s();
                    }
                }
            }
            if (hi0 == null || (c5137j42O = hi0.o()) == null) {
                return;
            }
            if (!c5137j42O.P) {
                for (HI0 hi0S = hi0.s(); hi0S != null; hi0S = hi0S.s()) {
                    C5137j42 c5137j42O2 = hi0S.o();
                    boolean z = false;
                    if (c5137j42O2 != null && c5137j42O2.P) {
                        z = true;
                    }
                    if (z) {
                        hi1 = hi0S;
                        break;
                    }
                }
                if (hi1 != null) {
                    hi0 = hi1;
                }
            }
            int i = hi0.P;
            if (c1599Pj1.a(i)) {
                D(this, z(i), 2048, 1, 8);
            }
        }
    }

    public final void I(HI0 hi0) {
        if (hi0.E() && !this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(hi0)) {
            int i = hi0.P;
            K02 k02 = (K02) this.q.f(i);
            K02 k03 = (K02) this.r.f(i);
            if (k02 == null && k03 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventJ = j(i, 4096);
            if (k02 != null) {
                accessibilityEventJ.setScrollX((int) ((Number) k02.a.a()).floatValue());
                accessibilityEventJ.setMaxScrollX((int) ((Number) k02.b.a()).floatValue());
            }
            if (k03 != null) {
                accessibilityEventJ.setScrollY((int) ((Number) k03.a.a()).floatValue());
                accessibilityEventJ.setMaxScrollY((int) ((Number) k03.b.a()).floatValue());
            }
            B(accessibilityEventJ);
        }
    }

    public final boolean J(C6477o42 c6477o42, int i, int i2, boolean z) {
        String strS;
        C5137j42 c5137j42 = c6477o42.d;
        C8352v42 c8352v42 = AbstractC4871i42.h;
        if (c5137j42.O.containsKey(c8352v42) && V93.h(c6477o42)) {
            InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) ((I0) c6477o42.d.e(c8352v42)).b;
            if (interfaceC0659Gi0 != null) {
                return ((Boolean) interfaceC0659Gi0.i(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
            return false;
        }
        if ((i == i2 && i2 == this.u) || (strS = s(c6477o42)) == null) {
            return false;
        }
        if (i < 0 || i != i2 || i2 > strS.length()) {
            i = -1;
        }
        this.u = i;
        boolean z2 = strS.length() > 0;
        int i3 = c6477o42.g;
        B(k(z(i3), z2 ? Integer.valueOf(this.u) : null, z2 ? Integer.valueOf(this.u) : null, z2 ? Integer.valueOf(strS.length()) : null, strS));
        F(i3);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b8 A[EDGE_INSN: B:28:0x00b8->B:29:0x00cc BREAK  A[LOOP:2: B:17:0x0051->B:27:0x00b6]] */
    public final ArrayList K(ArrayList arrayList, boolean z) {
        int i = 1;
        C1495Oj1 c1495Oj1 = VB0.a;
        C1495Oj1 c1495Oj2 = new C1495Oj1();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            l((C6477o42) arrayList.get(i2), arrayList2, c1495Oj2);
        }
        ArrayList arrayList3 = new ArrayList();
        int iF = AbstractC6820pM.f(arrayList2);
        if (iF >= 0) {
            int i3 = 0;
            while (true) {
                C6477o42 c6477o42 = (C6477o42) arrayList2.get(i3);
                if (i3 == 0) {
                    arrayList3.add(new C5911ly1(c6477o42.f(), AbstractC6820pM.k(c6477o42)));
                    break;
                }
                C6298nP1 c6298nP1F = c6477o42.f();
                C6298nP1 c6298nP1F2 = c6477o42.f();
                float f = c6298nP1F.b;
                float f2 = c6298nP1F2.d;
                boolean z2 = f >= f2;
                int iF2 = AbstractC6820pM.f(arrayList3);
                if (iF2 < 0) {
                    arrayList3.add(new C5911ly1(c6477o42.f(), AbstractC6820pM.k(c6477o42)));
                    break;
                }
                int i4 = 0;
                while (true) {
                    C6298nP1 c6298nP1 = (C6298nP1) ((C5911ly1) arrayList3.get(i4)).O;
                    float f3 = c6298nP1.b;
                    float f4 = c6298nP1.d;
                    boolean z3 = f3 >= f4;
                    if (!z2 && !z3 && Math.max(f, f3) < Math.min(f2, f4)) {
                        arrayList3.set(i4, new C5911ly1(new C6298nP1(Math.max(c6298nP1.a, 0.0f), Math.max(c6298nP1.b, f), Math.min(c6298nP1.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((C5911ly1) arrayList3.get(i4)).P));
                        ((List) ((C5911ly1) arrayList3.get(i4)).P).add(c6477o42);
                        break;
                    }
                    if (i4 == iF2) {
                        arrayList3.add(new C5911ly1(c6477o42.f(), AbstractC6820pM.k(c6477o42)));
                        break;
                    }
                    i4++;
                }
                if (i3 == iF) {
                    break;
                }
                i3++;
            }
        }
        AbstractC7891tM.t(arrayList3, C8751wa.d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i5 = 0; i5 < size2; i5++) {
            C5911ly1 c5911ly1 = (C5911ly1) arrayList3.get(i5);
            AbstractC7891tM.t((List) c5911ly1.P, new C0002Aa(new C0002Aa(z ? C8751wa.c : C8751wa.b), i));
            arrayList4.addAll((Collection) c5911ly1.P);
        }
        int size3 = 0;
        AbstractC7891tM.t(arrayList4, new C6876pa(size3));
        while (size3 <= AbstractC6820pM.f(arrayList4)) {
            List list = (List) c1495Oj2.f(((C6477o42) arrayList4.get(size3)).g);
            if (list != null) {
                if (u((C6477o42) arrayList4.get(size3))) {
                    size3++;
                } else {
                    arrayList4.remove(size3);
                }
                arrayList4.addAll(size3, list);
                size3 += list.size();
            } else {
                size3++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0093 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0095 A[LOOP:0: B:5:0x001d->B:31:0x0095, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x009f A[EDGE_INSN: B:93:0x009f->B:32:0x009f BREAK  A[LOOP:0: B:5:0x001d->B:31:0x0095], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [Ba] */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r29v0, types: [Ba] */
    public final void M() {
        ?? r13;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i;
        int i2;
        int[] iArr2;
        int iNumberOfTrailingZeros;
        C6745p42 c6745p42;
        C5137j42 c5137j42;
        C1599Pj1 c1599Pj1 = new C1599Pj1();
        C1599Pj1 c1599Pj2 = this.B;
        int[] iArr3 = c1599Pj2.b;
        long[] jArr3 = c1599Pj2.a;
        int length = jArr3.length - 2;
        C1495Oj1 c1495Oj1 = this.H;
        char c = 7;
        long j = -9187201950435737472L;
        int i3 = 8;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j2 = jArr3[i4];
                if ((((~j2) << c) & j2 & j) != j) {
                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i6 = 0; i6 < i5; i6++) {
                        if ((j2 & 255) < 128) {
                            int i7 = iArr3[(i4 << 3) + i6];
                            C7013q42 c7013q42 = (C7013q42) o().f(i7);
                            Object obj = null;
                            C6477o42 c6477o42 = c7013q42 != null ? c7013q42.a : null;
                            if (c6477o42 == null) {
                                c1599Pj1.a(i7);
                                c6745p42 = (C6745p42) c1495Oj1.f(i7);
                                if (c6745p42 != null) {
                                    Object obj2 = c5137j42.O.get(C7548s42.d);
                                    obj = (String) (obj2 != null ? obj2 : null);
                                }
                                E(i7, obj, 32);
                            } else if (!c6477o42.d.O.containsKey(C7548s42.d)) {
                                c1599Pj1.a(i7);
                                c6745p42 = (C6745p42) c1495Oj1.f(i7);
                                if (c6745p42 != null && (c5137j42 = c6745p42.a) != null) {
                                    Object obj3 = c5137j42.O.get(C7548s42.d);
                                    obj = (String) (obj3 != null ? obj3 : null);
                                }
                                E(i7, obj, 32);
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i5 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                    c = 7;
                    j = -9187201950435737472L;
                } else if (i4 != length) {
                    break;
                    break;
                } else {
                    i4++;
                    c = 7;
                    j = -9187201950435737472L;
                }
            }
        }
        int[] iArr4 = c1599Pj1.b;
        long[] jArr4 = c1599Pj1.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i8 = 0;
            while (true) {
                long j3 = jArr4[i8];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i9 = 8 - ((~(i8 - length2)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j3 & 255) < 128) {
                            int i11 = iArr4[(i8 << 3) + i10];
                            int iHashCode = Integer.hashCode(i11) * (-862048943);
                            int i12 = iHashCode ^ (iHashCode << 16);
                            int i13 = i12 & 127;
                            int i14 = c1599Pj2.c;
                            int i15 = (i12 >>> 7) & i14;
                            int i16 = 0;
                            while (true) {
                                long[] jArr5 = c1599Pj2.a;
                                int i17 = i15 >> 3;
                                jArr2 = jArr4;
                                int i18 = (i15 & 7) << 3;
                                long j4 = (jArr5[i17] >>> i18) | ((jArr5[i17 + 1] << (64 - i18)) & ((-i18) >> 63));
                                iArr2 = iArr4;
                                i = length2;
                                long j5 = (((long) i13) * 72340172838076673L) ^ j4;
                                long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
                                while (j6 != 0) {
                                    iNumberOfTrailingZeros = (i15 + (Long.numberOfTrailingZeros(j6) >> 3)) & i14;
                                    int i19 = i13;
                                    if (c1599Pj2.b[iNumberOfTrailingZeros] == i11) {
                                        break;
                                    }
                                    j6 &= j6 - 1;
                                    i13 = i19;
                                }
                                int i20 = i13;
                                if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                i16 += 8;
                                i15 = (i15 + i16) & i14;
                                iArr4 = iArr2;
                                length2 = i;
                                jArr4 = jArr2;
                                i13 = i20;
                            }
                            int i21 = iNumberOfTrailingZeros;
                            if (i21 >= 0) {
                                c1599Pj2.f(i21);
                            }
                            i2 = 8;
                        } else {
                            jArr2 = jArr4;
                            i = length2;
                            i2 = i3;
                            iArr2 = iArr4;
                        }
                        j3 >>= i2;
                        i10++;
                        iArr4 = iArr2;
                        length2 = i;
                        jArr4 = jArr2;
                        i3 = i2;
                    }
                    jArr = jArr4;
                    int i22 = length2;
                    int i23 = i3;
                    iArr = iArr4;
                    if (i9 != i23) {
                        break;
                    } else {
                        length2 = i22;
                    }
                } else {
                    jArr = jArr4;
                    iArr = iArr4;
                }
                if (i8 == length2) {
                    break;
                }
                i8++;
                iArr4 = iArr;
                jArr4 = jArr;
                i3 = 8;
            }
        }
        c1495Oj1.a();
        C1495Oj1 c1495Oj1O = o();
        int[] iArr5 = c1495Oj1O.b;
        Object[] objArr = c1495Oj1O.c;
        long[] jArr6 = c1495Oj1O.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i24 = 0;
            while (true) {
                long j7 = jArr6[i24];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i25 = 8 - ((~(i24 - length3)) >>> 31);
                    for (int i26 = 0; i26 < i25; i26++) {
                        if ((j7 & 255) < 128) {
                            int i27 = (i24 << 3) + i26;
                            int i28 = iArr5[i27];
                            C7013q42 c7013q43 = (C7013q42) objArr[i27];
                            C5137j42 c5137j43 = c7013q43.a.d;
                            C8352v42 c8352v42 = C7548s42.d;
                            boolean zContainsKey = c5137j43.O.containsKey(c8352v42);
                            C6477o42 c6477o43 = c7013q43.a;
                            if (zContainsKey && c1599Pj2.a(i28)) {
                                E(i28, (String) c6477o43.d.e(c8352v42), 16);
                            }
                            c1495Oj1.i(i28, new C6745p42(c6477o43, o()));
                        }
                        j7 >>= 8;
                    }
                    r13 = this;
                    r13 = r13;
                    if (i25 != 8) {
                        break;
                    }
                } else {
                    r13 = this;
                }
                if (i24 == length3) {
                    break;
                } else {
                    i24++;
                }
            }
        } else {
            r13 = this;
        }
        r13.I = new C6745p42(r13.d.getSemanticsOwner().a(), o());
    }

    @Override // defpackage.L0
    public final C3514d1 a(View view) {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i, C2979b1 c2979b1, String str, Bundle bundle) {
        C6477o42 c6477o42;
        GA2 ga2D;
        RectF rectF;
        C7013q42 c7013q42 = (C7013q42) o().f(i);
        if (c7013q42 == null || (c6477o42 = c7013q42.a) == null) {
            return;
        }
        String strS = s(c6477o42);
        boolean zB = AbstractC2894ag3.b(str, this.E);
        AccessibilityNodeInfo accessibilityNodeInfo = c2979b1.a;
        if (zB) {
            int iE = this.C.e(i);
            if (iE != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE);
                return;
            }
            return;
        }
        if (AbstractC2894ag3.b(str, this.F)) {
            int iE2 = this.D.e(i);
            if (iE2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, iE2);
                return;
            }
            return;
        }
        C8352v42 c8352v42 = AbstractC4871i42.a;
        C5137j42 c5137j42 = c6477o42.d;
        AbstractC0472En1 abstractC0472En1 = null;
        if (!c5137j42.O.containsKey(c8352v42) || bundle == null || !AbstractC2894ag3.b(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            C8352v42 c8352v43 = C7548s42.t;
            LinkedHashMap linkedHashMap = c5137j42.O;
            if (!linkedHashMap.containsKey(c8352v43) || bundle == null || !AbstractC2894ag3.b(str, "androidx.compose.ui.semantics.testTag")) {
                if (AbstractC2894ag3.b(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, c6477o42.g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(c8352v43);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i3 <= 0 || i2 < 0) {
            return;
        }
        if (i2 < (strS != null ? strS.length() : Reader.READ_DONE) && (ga2D = AbstractC9167y63.d(c5137j42)) != null) {
            ArrayList arrayList = new ArrayList();
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i2 + i4;
                if (i5 >= ga2D.a.a.O.length()) {
                    arrayList.add(abstractC0472En1);
                } else {
                    C6298nP1 c6298nP1B = ga2D.b(i5);
                    AbstractC0472En1 abstractC0472En1C = c6477o42.c();
                    long jT = 0;
                    if (abstractC0472En1C != null) {
                        if (!abstractC0472En1C.Z0().a0) {
                            abstractC0472En1C = abstractC0472En1;
                        }
                        if (abstractC0472En1C != null) {
                            jT = abstractC0472En1C.T(0L);
                        }
                    }
                    C6298nP1 c6298nP1L = c6298nP1B.l(jT);
                    C6298nP1 c6298nP1E = c6477o42.e();
                    C6298nP1 c6298nP1H = c6298nP1L.j(c6298nP1E) ? c6298nP1L.h(c6298nP1E) : abstractC0472En1;
                    if (c6298nP1H != 0) {
                        long jA = R73.a(c6298nP1H.a, c6298nP1H.b);
                        C6608oa c6608oa = this.d;
                        long jO = c6608oa.o(jA);
                        long jO2 = c6608oa.o(R73.a(c6298nP1H.c, c6298nP1H.d));
                        rectF = new RectF(C1935Sp1.e(jO), C1935Sp1.f(jO), C1935Sp1.e(jO2), C1935Sp1.f(jO2));
                    } else {
                        rectF = null;
                    }
                    arrayList.add(rectF);
                }
                i4++;
                abstractC0472En1 = null;
            }
            accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
        }
    }

    public final Rect f(C7013q42 c7013q42) {
        Rect rect = c7013q42.b;
        long jA = R73.a(rect.left, rect.top);
        C6608oa c6608oa = this.d;
        long jO = c6608oa.o(jA);
        long jO2 = c6608oa.o(R73.a(rect.right, rect.bottom));
        return new Rect((int) Math.floor(C1935Sp1.e(jO)), (int) Math.floor(C1935Sp1.f(jO)), (int) Math.ceil(C1935Sp1.e(jO2)), (int) Math.ceil(C1935Sp1.f(jO2)));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[Catch: all -> 0x0031, LOOP:0: B:35:0x0082->B:36:0x0084, LOOP_END, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009a A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002c, B:25:0x0059, B:29:0x006c, B:31:0x0074, B:34:0x007f, B:36:0x0084, B:37:0x0093, B:39:0x009a, B:40:0x00a3, B:20:0x0042), top: B:51:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x007d -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00be -> B:43:0x00c1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(defpackage.InterfaceC4174fU r12) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0106Ba.g(fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00da A[DONT_INVERT, PHI: r10
  0x00da: PHI (r10v2 boolean) = (r10v1 boolean), (r10v4 boolean) binds: [B:19:0x0054, B:49:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x00dc A[LOOP:0: B:18:0x0046->B:51:0x00dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2 A[EDGE_INSN: B:58:0x00e2->B:52:0x00e2 BREAK  A[LOOP:0: B:18:0x0046->B:51:0x00dc], SYNTHETIC] */
    public final boolean h(int i, long j, boolean z) {
        C8352v42 c8352v42;
        int i2;
        K02 k02;
        int i3 = 0;
        if (!AbstractC2894ag3.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        C1495Oj1 c1495Oj1O = o();
        if (!C1935Sp1.c(j, 9205357640488583168L) && C1935Sp1.g(j)) {
            if (z) {
                c8352v42 = C7548s42.p;
            } else {
                if (z) {
                    throw new C6288nN();
                }
                c8352v42 = C7548s42.o;
            }
            Object[] objArr = c1495Oj1O.c;
            long[] jArr = c1495Oj1O.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                boolean z2 = false;
                while (true) {
                    long j2 = jArr[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                        i3 = 0;
                    } else {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = i3;
                        while (i7 < i6) {
                            if ((j2 & 255) < 128) {
                                C7013q42 c7013q42 = (C7013q42) objArr[(i4 << 3) + i7];
                                if (Lf3.i(c7013q42.b).a(j) && (k02 = (K02) Mh3.c(c7013q42.a.d, c8352v42)) != null) {
                                    boolean z3 = k02.c;
                                    int i8 = z3 ? -i : i;
                                    if (i == 0 && z3) {
                                        i8 = -1;
                                    }
                                    InterfaceC0035Ai0 interfaceC0035Ai0 = k02.a;
                                    if (i8 >= 0 ? ((Number) interfaceC0035Ai0.a()).floatValue() < ((Number) k02.b.a()).floatValue() : ((Number) interfaceC0035Ai0.a()).floatValue() > 0.0f) {
                                        z2 = true;
                                    }
                                }
                                i2 = 8;
                            } else {
                                i2 = i5;
                            }
                            j2 >>= i2;
                            i7++;
                            i5 = i2;
                        }
                        if (i6 != i5) {
                            break;
                        }
                        if (i4 != length) {
                            break;
                        }
                        i4++;
                        i3 = 0;
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final void i() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (t()) {
                A(this.d.getSemanticsOwner().a(), this.I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                G(o());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    M();
                } finally {
                    Trace.endSection();
                }
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final AccessibilityEvent j(int i, int i2) {
        C7013q42 c7013q42;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        C6608oa c6608oa = this.d;
        accessibilityEventObtain.setPackageName(c6608oa.getContext().getPackageName());
        accessibilityEventObtain.setSource(c6608oa, i);
        if (t() && (c7013q42 = (C7013q42) o().f(i)) != null) {
            accessibilityEventObtain.setPassword(c7013q42.a.d.O.containsKey(C7548s42.C));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent k(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventJ = j(i, 8192);
        if (num != null) {
            accessibilityEventJ.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventJ.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventJ.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventJ.getText().add(charSequence);
        }
        return accessibilityEventJ;
    }

    public final void l(C6477o42 c6477o42, ArrayList arrayList, C1495Oj1 c1495Oj1) {
        boolean zI = V93.i(c6477o42);
        Object obj = c6477o42.d.O.get(C7548s42.l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = c6477o42.g;
        if ((zBooleanValue || u(c6477o42)) && o().c(i)) {
            arrayList.add(c6477o42);
        }
        if (zBooleanValue) {
            c1495Oj1.i(i, K(new ArrayList(C6477o42.h(c6477o42, false, 7)), zI));
            return;
        }
        List listH = C6477o42.h(c6477o42, false, 7);
        int size = listH.size();
        for (int i2 = 0; i2 < size; i2++) {
            l((C6477o42) listH.get(i2), arrayList, c1495Oj1);
        }
    }

    public final int m(C6477o42 c6477o42) {
        C5137j42 c5137j42 = c6477o42.d;
        if (!c5137j42.O.containsKey(C7548s42.a)) {
            C8352v42 c8352v42 = C7548s42.y;
            C5137j42 c5137j43 = c6477o42.d;
            if (c5137j43.O.containsKey(c8352v42)) {
                return (int) (4294967295L & ((SA2) c5137j43.e(c8352v42)).a);
            }
        }
        return this.u;
    }

    public final int n(C6477o42 c6477o42) {
        C5137j42 c5137j42 = c6477o42.d;
        if (!c5137j42.O.containsKey(C7548s42.a)) {
            C8352v42 c8352v42 = C7548s42.y;
            C5137j42 c5137j43 = c6477o42.d;
            if (c5137j43.O.containsKey(c8352v42)) {
                return (int) (((SA2) c5137j43.e(c8352v42)).a >> 32);
            }
        }
        return this.u;
    }

    public final C1495Oj1 o() {
        if (this.y) {
            this.y = false;
            this.A = AbstractC9167y63.a(this.d.getSemanticsOwner());
            if (t()) {
                C1287Mj1 c1287Mj1 = this.C;
                c1287Mj1.a();
                C1287Mj1 c1287Mj2 = this.D;
                c1287Mj2.a();
                C7013q42 c7013q42 = (C7013q42) o().f(-1);
                C6477o42 c6477o42 = c7013q42 != null ? c7013q42.a : null;
                ArrayList arrayListK = K(AbstractC6820pM.k(c6477o42), V93.i(c6477o42));
                int iF = AbstractC6820pM.f(arrayListK);
                int i = 1;
                if (1 <= iF) {
                    while (true) {
                        int i2 = ((C6477o42) arrayListK.get(i - 1)).g;
                        int i3 = ((C6477o42) arrayListK.get(i)).g;
                        c1287Mj1.g(i2, i3);
                        c1287Mj2.g(i3, i2);
                        if (i == iF) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.A;
    }

    public final String q(C6477o42 c6477o42) {
        Object objC = Mh3.c(c6477o42.d, C7548s42.b);
        C8352v42 c8352v42 = C7548s42.B;
        C5137j42 c5137j42 = c6477o42.d;
        EnumC2767aC2 enumC2767aC2 = (EnumC2767aC2) Mh3.c(c5137j42, c8352v42);
        C8352v42 c8352v43 = C7548s42.s;
        LinkedHashMap linkedHashMap = c5137j42.O;
        Object obj = linkedHashMap.get(c8352v43);
        Object string = null;
        if (obj == null) {
            obj = null;
        }
        C6058mW1 c6058mW1 = (C6058mW1) obj;
        int i = 0;
        C6608oa c6608oa = this.d;
        if (enumC2767aC2 != null) {
            int iOrdinal = enumC2767aC2.ordinal();
            if (iOrdinal == 0) {
                if ((c6058mW1 == null ? false : C6058mW1.a(c6058mW1.a, 2)) && objC == null) {
                    objC = c6608oa.getContext().getResources().getString(R.string.state_on);
                }
            } else if (iOrdinal == 1) {
                if ((c6058mW1 == null ? false : C6058mW1.a(c6058mW1.a, 2)) && objC == null) {
                    objC = c6608oa.getContext().getResources().getString(R.string.state_off);
                }
            } else if (iOrdinal == 2 && objC == null) {
                objC = c6608oa.getContext().getResources().getString(R.string.indeterminate);
            }
        }
        Object obj2 = linkedHashMap.get(C7548s42.A);
        if (obj2 == null) {
            obj2 = null;
        }
        Boolean bool = (Boolean) obj2;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (!(c6058mW1 == null ? false : C6058mW1.a(c6058mW1.a, 4)) && objC == null) {
                objC = zBooleanValue ? c6608oa.getContext().getResources().getString(R.string.selected) : c6608oa.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj3 = linkedHashMap.get(C7548s42.c);
        if (obj3 == null) {
            obj3 = null;
        }
        TL1 tl1 = (TL1) obj3;
        if (tl1 != null) {
            if (tl1 != TL1.d) {
                if (objC == null) {
                    C7875tI c7875tI = tl1.b;
                    float f = c7875tI.b;
                    float f2 = c7875tI.a;
                    float f3 = ((f - f2) > 0.0f ? 1 : ((f - f2) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (tl1.a - f2) / (c7875tI.b - f2);
                    if (f3 < 0.0f) {
                        f3 = 0.0f;
                    }
                    if (f3 > 1.0f) {
                        f3 = 1.0f;
                    }
                    if (!(f3 == 0.0f)) {
                        i = (f3 == 1.0f ? 1 : 0) != 0 ? 100 : AbstractC9316yf3.i(Math.round(f3 * 100), 1, 99);
                    }
                    objC = c6608oa.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(i));
                }
            } else if (objC == null) {
                objC = c6608oa.getContext().getResources().getString(R.string.in_progress);
            }
        }
        C8352v42 c8352v44 = C7548s42.x;
        if (linkedHashMap.containsKey(c8352v44)) {
            C5137j42 c5137j42I = new C6477o42(c6477o42.a, true, c6477o42.c, c5137j42).i();
            Collection collection = (Collection) Mh3.c(c5137j42I, C7548s42.a);
            if (collection == null || collection.isEmpty()) {
                C8352v42 c8352v45 = C7548s42.u;
                LinkedHashMap linkedHashMap2 = c5137j42I.O;
                Object obj4 = linkedHashMap2.get(c8352v45);
                if (obj4 == null) {
                    obj4 = null;
                }
                Collection collection2 = (Collection) obj4;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj5 = linkedHashMap2.get(c8352v44);
                    if (obj5 == null) {
                        obj5 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj5;
                    if (charSequence == null || charSequence.length() == 0) {
                        string = c6608oa.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            objC = string;
        }
        return (String) objC;
    }

    public final boolean t() {
        return this.g.isEnabled() && (this.k.isEmpty() ^ true);
    }

    public final boolean u(C6477o42 c6477o42) {
        List list = (List) Mh3.c(c6477o42.d, C7548s42.a);
        boolean z = ((list != null ? (String) AbstractC6552oM.K(list) : null) == null && r(c6477o42) == null && q(c6477o42) == null && !p(c6477o42)) ? false : true;
        if (c6477o42.d.P) {
            return true;
        }
        return c6477o42.n() && z;
    }

    public final void v(HI0 hi0) {
        if (this.w.add(hi0)) {
            this.x.s(UG2.a);
        }
    }

    public final int z(int i) {
        if (i == this.d.getSemanticsOwner().a().g) {
            return -1;
        }
        return i;
    }
}
