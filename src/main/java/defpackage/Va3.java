package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class Va3 {
    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    public static LA1 a(String str) {
        Object nu1;
        JSONArray jSONArrayOptJSONArray;
        int i;
        int i2;
        JSONArray jSONArray;
        EnumC0323Dc0 enumC0323Dc0;
        try {
            nu1 = new JSONObject(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        JSONObject jSONObject = (JSONObject) nu1;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("rows")) == null) {
            return null;
        }
        LA1 la1 = new LA1();
        int length = jSONArrayOptJSONArray.length();
        int i3 = 0;
        while (i3 < length) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject == null) {
                jSONArray = jSONArrayOptJSONArray;
            } else {
                String strOptString = jSONObjectOptJSONObject.optString("id");
                String strOptString2 = jSONObjectOptJSONObject.optString("dir");
                int[] iArrD = AbstractC0094Ax.D(2);
                int length2 = iArrD.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        i = 0;
                        break;
                    }
                    int i5 = iArrD[i4];
                    if (AbstractC7055qD2.c(i5).equals(strOptString2)) {
                        i = i5;
                        break;
                    }
                    i4++;
                }
                if (i == 0) {
                    jSONArray = jSONArrayOptJSONArray;
                } else {
                    String strOptString3 = jSONObjectOptJSONObject.optString("stage");
                    int[] iArrD2 = AbstractC0094Ax.D(9);
                    int length3 = iArrD2.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length3) {
                            i2 = 0;
                            break;
                        }
                        int i7 = iArrD2[i6];
                        if (AbstractC7055qD2.d(i7).equals(strOptString3)) {
                            i2 = i7;
                            break;
                        }
                        i6++;
                    }
                    if (i2 == 0 || AbstractC8011tn2.o(strOptString)) {
                        jSONArray = jSONArrayOptJSONArray;
                    } else {
                        LinkedHashMap linkedHashMap = la1.a;
                        String strOptString4 = jSONObjectOptJSONObject.optString("name");
                        long jOptLong = jSONObjectOptJSONObject.optLong("size");
                        String strOptString5 = jSONObjectOptJSONObject.optString("mime");
                        String strOptString6 = jSONObjectOptJSONObject.optString("sha");
                        String strOptString7 = jSONObjectOptJSONObject.optString("file_id");
                        long jOptLong2 = jSONObjectOptJSONObject.optLong("done");
                        String strOptString8 = jSONObjectOptJSONObject.optString("failure");
                        EnumC0323Dc0[] enumC0323Dc0ArrValues = EnumC0323Dc0.values();
                        int length4 = enumC0323Dc0ArrValues.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 >= length4) {
                                jSONArray = jSONArrayOptJSONArray;
                                enumC0323Dc0 = null;
                                break;
                            }
                            jSONArray = jSONArrayOptJSONArray;
                            EnumC0323Dc0 enumC0323Dc1 = enumC0323Dc0ArrValues[i8];
                            int i9 = length4;
                            if (AbstractC2894ag3.b(enumC0323Dc1.O, strOptString8)) {
                                enumC0323Dc0 = enumC0323Dc1;
                                break;
                            }
                            i8++;
                            length4 = i9;
                            jSONArrayOptJSONArray = jSONArray;
                        }
                        linkedHashMap.put(strOptString, new KA1(strOptString, i, strOptString4, jOptLong, strOptString5, strOptString6, strOptString7, i2, jOptLong2, enumC0323Dc0, jSONObjectOptJSONObject.optString("detail"), jSONObjectOptJSONObject.optString("saved_as"), jSONObjectOptJSONObject.optString("where"), jSONObjectOptJSONObject.optString("open_uri"), jSONObjectOptJSONObject.optString("note"), jSONObjectOptJSONObject.optString("source"), jSONObjectOptJSONObject.optString("from"), jSONObjectOptJSONObject.optLong("started"), jSONObjectOptJSONObject.optLong("updated"), jSONObjectOptJSONObject.optBoolean("told"), jSONObjectOptJSONObject.optBoolean("acked"), jSONObjectOptJSONObject.optBoolean("hidden"), jSONObjectOptJSONObject.optBoolean("force")));
                    }
                }
            }
            i3++;
            jSONArrayOptJSONArray = jSONArray;
        }
        return la1;
    }

    public static ColorStateList b(Context context, int i) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        C7925tU1 c7925tU1;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        C8193uU1 c8193uU1 = new C8193uU1(resources, theme);
        synchronized (AbstractC8461vU1.c) {
            try {
                SparseArray sparseArray = (SparseArray) AbstractC8461vU1.b.get(c8193uU1);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (c7925tU1 = (C7925tU1) sparseArray.get(i)) == null) {
                    colorStateList = null;
                } else {
                    if (c7925tU1.b.equals(resources.getConfiguration())) {
                        if (theme != null || c7925tU1.c != 0) {
                            if (theme == null || c7925tU1.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = c7925tU1.a;
                    }
                    sparseArray.remove(i);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = AbstractC8461vU1.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 < 28 || i2 > 31) {
            try {
                colorStateListA = HM.a(resources, resources.getXml(i), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateListA == null) {
            return AbstractC7657sU1.b(resources, i, theme);
        }
        synchronized (AbstractC8461vU1.c) {
            try {
                WeakHashMap weakHashMap = AbstractC8461vU1.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(c8193uU1);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(c8193uU1, sparseArray2);
                }
                sparseArray2.append(i, new C7925tU1(colorStateListA, c8193uU1.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static Drawable c(Context context, int i) {
        return C7389rU1.c().e(context, i);
    }

    public static final InterfaceC3170bi1 d(InterfaceC3170bi1 interfaceC3170bi1, E92 e92, long j, C8427vM c8427vM, float f, EnumC7423rc1 enumC7423rc1, F91 f91, float f2, boolean z) {
        List listI;
        List listI2;
        EN0 en0;
        int iOrdinal = enumC7423rc1.ordinal();
        GD0 gd0 = AbstractC5416k63.a;
        InterfaceC3170bi1 interfaceC3170bi1B = C2527Yh1.b;
        if (iOrdinal == 0) {
            long j2 = C8427vM.b;
            InterfaceC3170bi1 interfaceC3170bi1B2 = a.b(AbstractC7183qh3.a(AbstractC5580ki3.c(interfaceC3170bi1, f, e92, false, C8427vM.b(0.5f, j2), C8427vM.b(0.5f, j2)), e92), j, gd0);
            if (c8427vM != null) {
                interfaceC3170bi1B = C4401gJ2.b(1, c8427vM.a, interfaceC3170bi1B, e92);
            }
            return interfaceC3170bi1B2.k(interfaceC3170bi1B);
        }
        boolean z2 = f91.t;
        if (iOrdinal == 1) {
            float f3 = f * 3.0f;
            long j3 = C8427vM.b;
            InterfaceC3170bi1 interfaceC3170bi1B3 = a.b(AbstractC7183qh3.a(AbstractC5580ki3.c(interfaceC3170bi1, f3, e92, false, C8427vM.b(z2 ? 0.18f : 0.75f, j3), C8427vM.b(z2 ? 0.22f : 0.85f, j3)), e92), C8427vM.b(z2 ? 0.92f : 0.58f, j), gd0);
            if (z2) {
                long j4 = C8427vM.d;
                listI = AbstractC6820pM.i(new C8427vM(C8427vM.b(0.55f, j4)), new C8427vM(C8427vM.b(0.06f, j4)));
            } else {
                long j5 = C8427vM.d;
                listI = AbstractC6820pM.i(new C8427vM(C8427vM.b(0.075f, j5)), new C8427vM(C8427vM.b(0.012f, j5)));
            }
            InterfaceC3170bi1 interfaceC3170bi1A = a.a(interfaceC3170bi1B3, C0675Gm0.d0(listI, 0.0f, 0.0f, 14), e92, 4);
            float f4 = 1;
            if (z2) {
                listI2 = AbstractC6820pM.i(new C8427vM(C8427vM.b(0.1f, j3)), new C8427vM(C8427vM.b(0.05f, j3)));
            } else {
                long j6 = C8427vM.d;
                listI2 = AbstractC6820pM.i(new C8427vM(C8427vM.b(0.26f, j6)), new C8427vM(C8427vM.b(0.05f, j6)));
            }
            return interfaceC3170bi1A.k(new BorderModifierNodeElement(f4, C0675Gm0.L(14, 0L, listI2), e92));
        }
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
            KH kh = KH.Q;
            C4506gi.a.a();
            return AbstractC7183qh3.a(AbstractC6647oh3.f(interfaceC3170bi1, kh, ((K10) AbstractC9316yf3.d(new K10(C4506gi.b().P * 32), new K10(20))).O), e92);
        }
        float f5 = 4;
        float f6 = Float.compare(f, f5) > 0 ? AbstractC5140j50.c : AbstractC5140j50.a;
        float f7 = Float.compare(f, f5) > 0 ? AbstractC5140j50.d : AbstractC5140j50.b;
        long j7 = f91.f;
        C5911ly1 c5911ly1 = z2 ? new C5911ly1(new C8427vM(C8427vM.b(0.55f, AbstractC7296r73.b(0.72f, j7))), new C8427vM(C8427vM.d)) : new C5911ly1(new C8427vM(AbstractC7296r73.b(0.5f, j7)), new C8427vM(AbstractC7296r73.b(2.7f, j7)));
        long j8 = ((C8427vM) c5911ly1.O).a;
        long j9 = ((C8427vM) c5911ly1.P).a;
        if (Build.VERSION.SDK_INT >= 28) {
            interfaceC3170bi1B = androidx.compose.ui.draw.a.a(interfaceC3170bi1B, new C6403nn1(f2, f6, f7, j8, j9));
        }
        InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(interfaceC3170bi1.k(interfaceC3170bi1B), e92);
        if (z) {
            en0 = new EN0(AbstractC6820pM.i(new C8427vM(AbstractC7296r73.b(z2 ? 0.92f : 0.72f, j)), new C8427vM(AbstractC7296r73.b(z2 ? 1.0f : 1.1f, j))), null, 0L, R73.a(320.0f, 320.0f), 0);
        } else {
            en0 = new EN0(AbstractC6820pM.i(new C8427vM(AbstractC7296r73.b(z2 ? 1.03f : 1.34f, j)), new C8427vM(AbstractC7296r73.b(z2 ? 0.93f : 0.74f, j))), null, 0L, R73.a(320.0f, 320.0f), 0);
        }
        InterfaceC3170bi1 interfaceC3170bi1A3 = a.a(interfaceC3170bi1A2, en0, e92, 4);
        Float fValueOf = Float.valueOf(0.0f);
        long j10 = C8427vM.d;
        return C4401gJ2.b(1, z2 ? C8427vM.b(0.06f, C8427vM.b) : C8427vM.b(0.08f, j10), a.a(interfaceC3170bi1A3, C0675Gm0.e0(new C5911ly1[]{new C5911ly1(fValueOf, new C8427vM(C8427vM.b(z2 ? 0.9f : 0.14f, j10))), new C5911ly1(Float.valueOf(0.045f), new C8427vM(C8427vM.g))}, 0.0f, 14), e92, 4), e92);
    }

    public static final ZA2 e(ZA2 za2, EnumC8144uI0 enumC8144uI0) {
        int i;
        C7192qj2 c7192qj2 = za2.a;
        InterfaceC7578sA2 interfaceC7578sA2 = AbstractC7459rj2.d;
        InterfaceC7578sA2 interfaceC7578sA3 = c7192qj2.a;
        if (interfaceC7578sA3.equals(C7310rA2.a)) {
            interfaceC7578sA3 = AbstractC7459rj2.d;
        }
        InterfaceC7578sA2 interfaceC7578sA4 = interfaceC7578sA3;
        long j = c7192qj2.b;
        if (Xa3.n(j)) {
            j = AbstractC7459rj2.a;
        }
        long j2 = j;
        C1794Rg0 c1794Rg0 = c7192qj2.c;
        if (c1794Rg0 == null) {
            c1794Rg0 = C1794Rg0.S;
        }
        C1794Rg0 c1794Rg1 = c1794Rg0;
        C1378Ng0 c1378Ng0 = c7192qj2.d;
        C1378Ng0 c1378Ng1 = new C1378Ng0(c1378Ng0 != null ? c1378Ng0.a : 0);
        C1482Og0 c1482Og0 = c7192qj2.e;
        C1482Og0 c1482Og1 = new C1482Og0(c1482Og0 != null ? c1482Og0.a : 1);
        AbstractC7442rg0 abstractC7442rg0 = c7192qj2.f;
        if (abstractC7442rg0 == null) {
            abstractC7442rg0 = AbstractC7442rg0.O;
        }
        AbstractC7442rg0 abstractC7442rg1 = abstractC7442rg0;
        String str = c7192qj2.g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j3 = c7192qj2.h;
        if (Xa3.n(j3)) {
            j3 = AbstractC7459rj2.b;
        }
        C5873lp c5873lp = c7192qj2.i;
        C5873lp c5873lp2 = new C5873lp(c5873lp != null ? c5873lp.a : 0.0f);
        C7846tA2 c7846tA2 = c7192qj2.j;
        if (c7846tA2 == null) {
            c7846tA2 = C7846tA2.c;
        }
        C7846tA2 c7846tA3 = c7846tA2;
        C9516zQ0 c9516zQ0U = c7192qj2.k;
        if (c9516zQ0U == null) {
            C9516zQ0 c9516zQ0 = C9516zQ0.Q;
            c9516zQ0U = AbstractC3581dF1.a.u();
        }
        C9516zQ0 c9516zQ1 = c9516zQ0U;
        long j4 = c7192qj2.l;
        if (j4 == 16) {
            j4 = AbstractC7459rj2.c;
        }
        long j5 = j4;
        C0521Ez2 c0521Ez2 = c7192qj2.m;
        if (c0521Ez2 == null) {
            c0521Ez2 = C0521Ez2.b;
        }
        C0521Ez2 c0521Ez3 = c0521Ez2;
        B92 b92 = c7192qj2.n;
        if (b92 == null) {
            b92 = B92.d;
        }
        B92 b93 = b92;
        AbstractC3525d30 abstractC3525d30 = c7192qj2.p;
        if (abstractC3525d30 == null) {
            abstractC3525d30 = C6892pd0.a;
        }
        C7192qj2 c7192qj3 = new C7192qj2(interfaceC7578sA4, j2, c1794Rg1, c1378Ng1, c1482Og1, abstractC7442rg1, str2, j3, c5873lp2, c7846tA3, c9516zQ1, j5, c0521Ez3, b93, c7192qj2.o, abstractC3525d30);
        int i2 = AbstractC7786sy1.b;
        C7518ry1 c7518ry1 = za2.b;
        int i3 = 5;
        int i4 = C9131xz2.b(c7518ry1.a, Integer.MIN_VALUE) ? 5 : c7518ry1.a;
        int i5 = c7518ry1.b;
        if (C0833Hz2.a(i5, 3)) {
            int iOrdinal = enumC8144uI0.ordinal();
            if (iOrdinal == 0) {
                i3 = 4;
                i = 1;
            } else {
                if (iOrdinal != 1) {
                    throw new C6288nN();
                }
                i = 1;
            }
        } else if (C0833Hz2.a(i5, Integer.MIN_VALUE)) {
            int iOrdinal2 = enumC8144uI0.ordinal();
            if (iOrdinal2 != 0) {
                i = 1;
                if (iOrdinal2 != 1) {
                    throw new C6288nN();
                }
                i3 = 2;
            } else {
                i = 1;
                i3 = 1;
            }
        } else {
            i = 1;
            i3 = i5;
        }
        long j6 = c7518ry1.c;
        if (Xa3.n(j6)) {
            j6 = AbstractC7786sy1.a;
        }
        C8114uA2 c8114uA2 = c7518ry1.d;
        if (c8114uA2 == null) {
            c8114uA2 = C8114uA2.c;
        }
        int i6 = c7518ry1.g;
        if (i6 == 0) {
            i6 = C9236yN0.b;
        }
        int i7 = c7518ry1.h;
        if (C1958Sv0.a(i7, Integer.MIN_VALUE)) {
            i7 = i;
        }
        OA2 oa2 = c7518ry1.i;
        if (oa2 == null) {
            oa2 = OA2.c;
        }
        return new ZA2(c7192qj3, new C7518ry1(i4, i3, j6, c8114uA2, c7518ry1.e, c7518ry1.f, i6, i7, oa2), za2.c);
    }
}
