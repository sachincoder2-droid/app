package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.ring.RingActivity;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes.dex */
public class UF0 implements QF0, AF2, InterfaceC5005ia2, InterfaceC4333g40, EN {
    public final /* synthetic */ int O;

    public /* synthetic */ UF0(int i) {
        this.O = i;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    public static final String g(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5 = -1;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = (i6 + length) / 2;
            while (i7 > i5 && bArr[i7] != 10) {
                i7 += i5;
            }
            int i8 = i7 + 1;
            int i9 = 1;
            while (true) {
                i2 = i8 + i9;
                if (bArr[i2] == 10) {
                    break;
                }
                i9++;
            }
            int i10 = i2 - i8;
            int i11 = i;
            boolean z2 = false;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b = bArr2[i11][i12];
                    byte[] bArr4 = AbstractC5471kJ2.a;
                    int i14 = b & 255;
                    z = z2;
                    i3 = i14;
                }
                byte b2 = bArr[i8 + i13];
                byte[] bArr5 = AbstractC5471kJ2.a;
                i4 = i3 - (b2 & 255);
                if (i4 != 0) {
                    break;
                }
                i13++;
                i12++;
                if (i13 == i10) {
                    break;
                }
                if (bArr2[i11].length != i12) {
                    z2 = z;
                } else {
                    if (i11 == bArr2.length - 1) {
                        break;
                    }
                    i11++;
                    z2 = true;
                    i12 = -1;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i15 = i10 - i13;
                    int length2 = bArr2[i11].length - i12;
                    int length3 = bArr2.length;
                    for (int i16 = i11 + 1; i16 < length3; i16++) {
                        length2 += bArr2[i16].length;
                    }
                    if (length2 < i15) {
                        length = i7;
                    } else if (length2 <= i15) {
                        return new String(bArr, i8, i10, StandardCharsets.UTF_8);
                    }
                }
                i6 = i2 + 1;
            } else {
                length = i7;
            }
            i5 = -1;
        }
        return null;
    }

    public static final String i(AbstractC9537zV1 abstractC9537zV1) {
        int i = RingActivity.j0;
        if (abstractC9537zV1 instanceof C9269yV1) {
            return ((C9269yV1) abstractC9537zV1).a;
        }
        if (abstractC9537zV1 instanceof C7929tV1) {
            return ((C7929tV1) abstractC9537zV1).a;
        }
        if (abstractC9537zV1 instanceof C8733wV1) {
            return ((C8733wV1) abstractC9537zV1).a;
        }
        if (abstractC9537zV1 instanceof C8197uV1) {
            return ((C8197uV1) abstractC9537zV1).a;
        }
        if (abstractC9537zV1 instanceof C8465vV1) {
            return ((C8465vV1) abstractC9537zV1).a;
        }
        if (AbstractC2894ag3.b(abstractC9537zV1, C9001xV1.a)) {
            return "";
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004e A[PHI: r4
  0x004e: PHI (r4v5 int) = (r4v2 int), (r4v3 int) binds: [B:21:0x004c, B:28:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    public static final boolean j(String str, String str2) {
        Map map = C5443kC2.d;
        if (AbstractC2894ag3.b(str, str2)) {
            return true;
        }
        if (Math.abs(str.length() - str2.length()) <= 1) {
            String str3 = str.length() <= str2.length() ? str : str2;
            if (str.length() <= str2.length()) {
                str = str2;
            }
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (i < str3.length() && i2 < str.length()) {
                if (str3.charAt(i) != str.charAt(i2)) {
                    i3++;
                    if (i3 <= 1) {
                        if (str3.length() == str.length()) {
                            i++;
                        }
                    }
                } else {
                    i++;
                }
                i2++;
            }
            if ((str3.length() - i) + (str.length() - i2) + i3 <= 1) {
                return true;
            }
        }
        return false;
    }

    public static final List k(String str) {
        Map map = C5443kC2.d;
        if (AbstractC8011tn2.o(str)) {
            return Q50.O;
        }
        String strE = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str)), " ");
        List list = C5443kC2.k;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (AbstractC5868ln2.x(strE, " " + ((String) ((C5911ly1) obj).O), false)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC8159uM.u(AbstractC5868ln2.d0((CharSequence) ((C5911ly1) it.next()).P, new char[]{' '}, 0, 6), arrayList2);
        }
        return arrayList2;
    }

    public static final C2193Vc l(int i, String str) {
        WeakHashMap weakHashMap = C7930tV2.v;
        return new C2193Vc(i, str);
    }

    public static final SJ2 m(int i, String str) {
        WeakHashMap weakHashMap = C7930tV2.v;
        return new SJ2(new C3564dB0(0, 0, 0, 0), str);
    }

    public static EnumC7691sc1 n(String str) {
        Object next;
        C5954m70 c5954m70 = EnumC7691sc1.V;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        do {
            if (!c2974b0K.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0K.next();
        } while (!AbstractC2894ag3.b(((EnumC7691sc1) next).O, str));
        EnumC7691sc1 enumC7691sc1 = (EnumC7691sc1) next;
        return enumC7691sc1 == null ? EnumC7691sc1.T : enumC7691sc1;
    }

    public static C7930tV2 o(C7639sQ c7639sQ) {
        C7930tV2 c7930tV2;
        View view = (View) c7639sQ.l(AndroidCompositionLocals_androidKt.f);
        WeakHashMap weakHashMap = C7930tV2.v;
        synchronized (weakHashMap) {
            try {
                Object c7930tV3 = weakHashMap.get(view);
                if (c7930tV3 == null) {
                    c7930tV3 = new C7930tV2(view);
                    weakHashMap.put(view, c7930tV3);
                }
                c7930tV2 = (C7930tV2) c7930tV3;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean zI = c7639sQ.i(c7930tV2) | c7639sQ.i(view);
        Object objQ = c7639sQ.Q();
        if (zI || objQ == C6300nQ.a) {
            objQ = new C2080Tz2(17, c7930tV2, view);
            c7639sQ.l0(objQ);
        }
        A03.a(c7930tV2, (InterfaceC0139Bi0) objQ, c7639sQ);
        return c7930tV2;
    }

    public static C7131qW2 p(Set set, Collection collection) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String str2 = (String) C5443kC2.j.get(str);
            if (str2 != null) {
                linkedHashSet.addAll(AbstractC5868ln2.d0(str2, new char[]{' '}, 0, 6));
            }
            Iterator it2 = r(str).iterator();
            while (it2.hasNext()) {
                String str3 = (String) C5443kC2.j.get((String) it2.next());
                if (str3 != null) {
                    linkedHashSet.addAll(AbstractC5868ln2.d0(str3, new char[]{' '}, 0, 6));
                }
            }
        }
        linkedHashSet.removeAll(set);
        linkedHashSet.removeAll(C5443kC2.h);
        Iterator it3 = collection.iterator();
        while (it3.hasNext()) {
            String str4 = (String) it3.next();
            if (!set.contains(str4)) {
                linkedHashSet.add(str4);
            }
        }
        return new C7131qW2(16, set, linkedHashSet);
    }

    public static List r(String str) {
        if (str.length() < 4) {
            return Q50.O;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "oo", "u", false), "ee", "i", false), "aa", "a", false);
        if (strR.length() > 3 && AbstractC8011tn2.l(strR, "h", false)) {
            strR = AbstractC5868ln2.B(1, strR);
        }
        LinkedHashSet<String> linkedHashSet2 = new LinkedHashSet(PU0.f(2));
        AbstractC0450Ei.O(new String[]{str, strR}, linkedHashSet2);
        for (String str2 : linkedHashSet2) {
            if (!AbstractC2894ag3.b(str2, str)) {
                linkedHashSet.add(str2);
            }
            for (String str3 : C5443kC2.l) {
                if (AbstractC8011tn2.l(str2, str3, false) && str2.length() - str3.length() >= 3) {
                    linkedHashSet.add(AbstractC5868ln2.B(str3.length(), str2));
                }
            }
        }
        return AbstractC6552oM.q0(linkedHashSet);
    }

    public static Set u(String str) {
        List listO = AbstractC0094Ax.o("[^a-z0-9]+", 0, AbstractC6392nk2.i(str).toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            String str2 = (String) obj;
            if (str2.length() > 1 && !C5443kC2.h.contains(str2)) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }

    @Override // defpackage.QF0
    public int B(KeyEvent keyEvent) {
        int i = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
            long jA = Fg3.a(keyEvent.getKeyCode());
            if (C3580dF0.a(jA, OU0.i)) {
                i = 41;
            } else if (C3580dF0.a(jA, OU0.j)) {
                i = 42;
            } else if (C3580dF0.a(jA, OU0.k)) {
                i = 33;
            } else if (C3580dF0.a(jA, OU0.l)) {
                i = 34;
            }
        } else if (keyEvent.isAltPressed()) {
            long jA2 = Fg3.a(keyEvent.getKeyCode());
            if (C3580dF0.a(jA2, OU0.i)) {
                i = 9;
            } else if (C3580dF0.a(jA2, OU0.j)) {
                i = 10;
            } else if (C3580dF0.a(jA2, OU0.k)) {
                i = 15;
            } else if (C3580dF0.a(jA2, OU0.l)) {
                i = 16;
            }
        }
        return i == 0 ? TF0.a.B(keyEvent) : i;
    }

    @Override // defpackage.AF2
    public boolean a() {
        if (C8938xF2.O.a()) {
            C8938xF2 c8938xF2 = C8938xF2.O;
            if (Integer.valueOf(C8938xF2.b()).intValue() >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.InterfaceC5005ia2
    public InterfaceC9308ye0 b(C6676oo2 c6676oo2) {
        return new C0539Fe0();
    }

    @Override // defpackage.AF2
    public KF2 c() {
        return C8938xF2.O.c();
    }

    @Override // defpackage.InterfaceC4333g40
    public int d(Context context, String str) {
        return C4869i40.a(context, str);
    }

    @Override // defpackage.InterfaceC4333g40
    public int e(Context context, String str, boolean z) {
        return C4869i40.d(context, str, z);
    }

    @Override // defpackage.AF2
    public void f(List list, String str, InterfaceC0555Fi0 interfaceC0555Fi0) {
        if (a()) {
            C8938xF2.O.f(list, str, interfaceC0555Fi0);
        }
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        synchronized (Mg3.class) {
            byte b = (byte) (((byte) 1) | 2);
            if (b != 3) {
                StringBuilder sb = new StringBuilder();
                if ((b & 1) == 0) {
                    sb.append(" enableFirelog");
                }
                if ((b & 2) == 0) {
                    sb.append(" firelogEventType");
                }
                throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
            }
            C5302jg3 c5302jg3 = new C5302jg3();
            synchronized (Mg3.class) {
                try {
                    if (Mg3.a == null) {
                        Mg3.a = new C6627od3(1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new H53(0);
        }
        return new H53(0);
    }

    public C8097u70 q(Context context) {
        C8097u70 c8097u70 = C8097u70.e;
        if (c8097u70 == null) {
            synchronized (this) {
                c8097u70 = C8097u70.e;
                if (c8097u70 == null) {
                    c8097u70 = new C8097u70(context.getApplicationContext(), 1);
                    C8097u70.e = c8097u70;
                }
            }
        }
        return c8097u70;
    }

    public boolean s(CharSequence charSequence) {
        return false;
    }

    public void t(View view, int i, int i2) {
    }

    public String toString() {
        switch (this.O) {
            case 12:
                return "SharingStarted.Eagerly";
            default:
                return super.toString();
        }
    }

    public UF0() {
        this.O = 9;
        C8938xF2 c8938xF2 = C8938xF2.O;
    }
}
