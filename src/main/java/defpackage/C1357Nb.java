package defpackage;

import android.graphics.Typeface;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: Nb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1357Nb implements InterfaceC6983py1 {
    public final String a;
    public final ZA2 b;
    public final List c;
    public final List d;
    public final InterfaceC7175qg0 e;
    public final GY f;
    public final C8761wc g;
    public final CharSequence h;
    public final C8948xI0 i;
    public C2231Vl1 j;
    public final boolean k;
    public final int l;

    /* JADX WARN: Code duplicated, block: B:15:0x0075  */
    /* JADX WARN: Code duplicated, block: B:18:0x007e  */
    /* JADX WARN: Code duplicated, block: B:231:0x0412  */
    /* JADX WARN: Code duplicated, block: B:242:0x0446  */
    /* JADX WARN: Code duplicated, block: B:243:0x0450  */
    /* JADX WARN: Code duplicated, block: B:245:0x045b  */
    /* JADX WARN: Code duplicated, block: B:246:0x0461  */
    /* JADX WARN: Code duplicated, block: B:249:0x0471  */
    /* JADX WARN: Code duplicated, block: B:250:0x0476  */
    /* JADX WARN: Code duplicated, block: B:252:0x0481  */
    /* JADX WARN: Code duplicated, block: B:253:0x0487  */
    /* JADX WARN: Code duplicated, block: B:257:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:265:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:271:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:281:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:287:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:290:0x0539  */
    /* JADX WARN: Code duplicated, block: B:292:0x0540  */
    /* JADX WARN: Code duplicated, block: B:295:0x054e  */
    /* JADX WARN: Code duplicated, block: B:297:0x056f  */
    /* JADX WARN: Code duplicated, block: B:299:0x057b A[LOOP:5: B:298:0x0579->B:299:0x057b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:302:0x058c A[LOOP:6: B:301:0x058a->B:302:0x058c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:305:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:307:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:309:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:311:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:312:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:314:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:325:0x0611  */
    /* JADX WARN: Code duplicated, block: B:330:0x062b  */
    /* JADX WARN: Code duplicated, block: B:338:0x0645  */
    /* JADX WARN: Code duplicated, block: B:392:0x0770  */
    /* JADX WARN: Code duplicated, block: B:394:0x0777  */
    /* JADX WARN: Code duplicated, block: B:414:0x07dd  */
    /* JADX WARN: Code duplicated, block: B:418:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:420:0x0807 A[LOOP:4: B:419:0x0805->B:420:0x0807, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:423:0x0815  */
    /* JADX WARN: Code duplicated, block: B:426:0x0826  */
    /* JADX WARN: Instruction removed from duplicated block: B:418:0x07ed, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.util.ArrayList] */
    public C1357Nb(String str, ZA2 za2, List list, List list2, InterfaceC7175qg0 interfaceC7175qg0, GY gy) {
        boolean zBooleanValue;
        Locale locale;
        int i;
        C1253Mb c1253Mb;
        ?? arrayList;
        CharSequence charSequenceG;
        int i2;
        C8114uA2 c8114uA2;
        ArrayList arrayList2;
        int size;
        int i3;
        C7192qj2 c7192qj2;
        AbstractC7442rg0 abstractC7442rg0;
        boolean z;
        C7192qj2 c7192qj3;
        C4064f4 c4064f4;
        int size2;
        int i4;
        Integer[] numArr;
        int i5;
        int size3;
        int i6;
        Integer[] numArr2;
        int iIntValue;
        int i7;
        Integer num;
        int iIntValue2;
        int size4;
        int i8;
        ArrayList arrayList3;
        Integer[] numArr3;
        int i9;
        int i10;
        int i11;
        int i12;
        int size5;
        int i13;
        boolean z2;
        Spannable spannable;
        int i14;
        int size6;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Spannable spannable2;
        GY gy2;
        int i21;
        int i22;
        int i23;
        Object obj;
        C7192qj2 c7192qj4;
        boolean z3;
        long j;
        boolean zA;
        long j2;
        long jB;
        float fC;
        long jB2;
        float fC2;
        C5454kF1 c5454kF1;
        C5454kF1 c5454kF2;
        int i24;
        C0846Id c0846Id;
        Typeface typeface;
        C1357Nb c1357Nb = this;
        int i25 = 0;
        c1357Nb.a = str;
        c1357Nb.b = za2;
        c1357Nb.c = list;
        c1357Nb.d = list2;
        c1357Nb.e = interfaceC7175qg0;
        c1357Nb.f = gy;
        float fA = gy.a();
        C8761wc c8761wc = new C8761wc(1);
        ((TextPaint) c8761wc).density = fA;
        c8761wc.b = C0521Ez2.b;
        c8761wc.c = 3;
        c8761wc.d = B92.d;
        c1357Nb.g = c8761wc;
        if (AbstractC6612oa3.a(za2)) {
            C6666om0 c6666om0 = C8087u50.a;
            C6666om0 c6666om1 = C8087u50.a;
            InterfaceC2232Vl2 interfaceC2232Vl2F = (InterfaceC2232Vl2) c6666om1.P;
            if (interfaceC2232Vl2F == null) {
                if (C6748p50.c()) {
                    interfaceC2232Vl2F = c6666om1.F();
                    c6666om1.P = interfaceC2232Vl2F;
                } else {
                    interfaceC2232Vl2F = D03.a;
                }
            }
            zBooleanValue = ((Boolean) interfaceC2232Vl2F.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        c1357Nb.k = zBooleanValue;
        C7518ry1 c7518ry1 = za2.b;
        int i26 = c7518ry1.b;
        C7192qj2 c7192qj5 = za2.a;
        C9516zQ0 c9516zQ0 = c7192qj5.k;
        if (C0833Hz2.a(i26, 4)) {
            i = 2;
        } else if (C0833Hz2.a(i26, 5)) {
            i = 3;
        } else if (C0833Hz2.a(i26, 1)) {
            i = 0;
        } else if (C0833Hz2.a(i26, 2)) {
            i = 1;
        } else {
            if (!(C0833Hz2.a(i26, 3) ? true : C0833Hz2.a(i26, Integer.MIN_VALUE))) {
                throw new IllegalStateException("Invalid TextDirection.".toString());
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((c9516zQ0 == null || (locale = ((C9248yQ0) c9516zQ0.O.get(0)).a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i = 2;
            } else {
                i = 3;
            }
        }
        c1357Nb.l = i;
        C1253Mb c1253Mb2 = new C1253Mb(c1357Nb, i25);
        OA2 oa2 = c7518ry1.i;
        oa2 = oa2 == null ? OA2.c : oa2;
        c8761wc.setFlags(oa2.b ? c8761wc.getFlags() | 128 : c8761wc.getFlags() & (-129));
        int i27 = oa2.a;
        if (i27 == 1) {
            c8761wc.setFlags(c8761wc.getFlags() | 64);
            c8761wc.setHinting(0);
        } else if (i27 == 2) {
            c8761wc.getFlags();
            c8761wc.setHinting(1);
        } else if (i27 == 3) {
            c8761wc.getFlags();
            c8761wc.setHinting(0);
        } else {
            c8761wc.getFlags();
        }
        boolean z4 = !list.isEmpty();
        long jB3 = C3298cB2.b(c7192qj5.b);
        boolean zA2 = C3566dB2.a(jB3, 4294967296L);
        long j3 = c7192qj5.b;
        if (zA2) {
            c8761wc.setTextSize(gy.l0(j3));
        } else if (C3566dB2.a(jB3, 8589934592L)) {
            c8761wc.setTextSize(C3298cB2.c(j3) * c8761wc.getTextSize());
        }
        C1794Rg0 c1794Rg0 = c7192qj5.c;
        C1378Ng0 c1378Ng0 = c7192qj5.d;
        AbstractC7442rg0 abstractC7442rg1 = c7192qj5.f;
        if ((abstractC7442rg1 == null && c1378Ng0 == null && c1794Rg0 == null) ? false : true) {
            c1794Rg0 = c1794Rg0 == null ? C1794Rg0.S : c1794Rg0;
            int i28 = c1378Ng0 != null ? c1378Ng0.a : 0;
            C1482Og0 c1482Og0 = c7192qj5.e;
            int i29 = c1482Og0 != null ? c1482Og0.a : 1;
            C1357Nb c1357Nb2 = (C1357Nb) c1253Mb2.Q;
            InterfaceC5995mG2 interfaceC5995mG2B = ((C7710sg0) c1357Nb2.e).b(abstractC7442rg1, c1794Rg0, i28, i29);
            if (interfaceC5995mG2B instanceof C5727lG2) {
                typeface = (Typeface) ((C5727lG2) interfaceC5995mG2B).O;
            } else {
                C2231Vl1 c2231Vl1 = new C2231Vl1(interfaceC5995mG2B, c1357Nb2.j);
                c1357Nb2.j = c2231Vl1;
                typeface = (Typeface) c2231Vl1.R;
            }
            c8761wc.setTypeface(typeface);
        }
        DQ0 dq0 = DQ0.a;
        C9516zQ0 c9516zQ1 = c7192qj5.k;
        if (c9516zQ1 != null) {
            C9516zQ0 c9516zQ2 = C9516zQ0.Q;
            if (!c9516zQ1.equals(AbstractC3581dF1.a.u())) {
                dq0.b(c8761wc, c9516zQ1);
            }
        }
        String str2 = c7192qj5.g;
        if (str2 != null && !str2.equals("")) {
            c8761wc.setFontFeatureSettings(str2);
        }
        C7846tA2 c7846tA2 = c7192qj5.j;
        if (c7846tA2 != null && !c7846tA2.equals(C7846tA2.c)) {
            c8761wc.setTextScaleX(c8761wc.getTextScaleX() * c7846tA2.a);
            c8761wc.setTextSkewX(c8761wc.getTextSkewX() + c7846tA2.b);
        }
        InterfaceC7578sA2 interfaceC7578sA2 = c7192qj5.a;
        c8761wc.d(interfaceC7578sA2.a());
        c8761wc.c(interfaceC7578sA2.b(), 9205357640488583168L, interfaceC7578sA2.c());
        c8761wc.f(c7192qj5.n);
        c8761wc.g(c7192qj5.m);
        c8761wc.e(c7192qj5.p);
        long j4 = c7192qj5.h;
        if (!C3566dB2.a(C3298cB2.b(j4), 4294967296L) || C3298cB2.c(j4) == 0.0f) {
            c1253Mb = c1253Mb2;
            if (C3566dB2.a(C3298cB2.b(j4), 8589934592L)) {
                c8761wc.setLetterSpacing(C3298cB2.c(j4));
            }
        } else {
            float textScaleX = c8761wc.getTextScaleX() * c8761wc.getTextSize();
            float fL0 = gy.l0(j4);
            if (textScaleX != 0.0f) {
                c8761wc.setLetterSpacing(fL0 / textScaleX);
            }
            c1253Mb = c1253Mb2;
        }
        boolean z5 = z4 && C3566dB2.a(C3298cB2.b(j4), 4294967296L) && C3298cB2.c(j4) != 0.0f;
        long j5 = C8427vM.h;
        long j6 = c7192qj5.l;
        boolean z6 = (C8427vM.c(j6, j5) || C8427vM.c(j6, C8427vM.g)) ? false : true;
        C5873lp c5873lp = c7192qj5.i;
        boolean z7 = (c5873lp == null || Float.compare(c5873lp.a, 0.0f) == 0) ? false : true;
        C7192qj2 c7192qj6 = (z5 || z6 || z7) ? new C7192qj2(0L, 0L, null, null, null, null, null, z5 ? j4 : C3298cB2.c, z7 ? c5873lp : null, null, null, z6 ? j6 : j5, null, null, 63103) : null;
        if (c7192qj6 != null) {
            int size7 = list.size() + 1;
            arrayList = new ArrayList(size7);
            int i30 = 0;
            while (i30 < size7) {
                if (i30 == 0) {
                    c0846Id = new C0846Id(c7192qj6, 0, c1357Nb.a.length());
                    i24 = 1;
                } else {
                    i24 = 1;
                    c0846Id = (C0846Id) c1357Nb.c.get(i30 - 1);
                }
                arrayList.add(c0846Id);
                i30 += i24;
            }
        } else {
            arrayList = list;
        }
        String str3 = c1357Nb.a;
        float textSize = c1357Nb.g.getTextSize();
        ZA2 za3 = c1357Nb.b;
        List list3 = c1357Nb.d;
        GY gy3 = c1357Nb.f;
        boolean z8 = c1357Nb.k;
        C1046Kb c1046Kb = AbstractC1150Lb.a;
        if (z8 && C6748p50.c()) {
            C8669wF1 c8669wF1 = za3.c;
            E50 e50 = (c8669wF1 == null || (c5454kF2 = c8669wF1.b) == null) ? null : new E50(c5454kF2.b);
            charSequenceG = C6748p50.a().g(0, str3.length(), (e50 != null && e50.a == 2) ? 1 : 0, str3);
        } else {
            charSequenceG = str3;
        }
        if (!arrayList.isEmpty() || !list3.isEmpty() || !AbstractC2894ag3.b(za3.b.d, C8114uA2.c) || !Xa3.n(za3.b.c)) {
            Spannable spannableString = charSequenceG instanceof Spannable ? (Spannable) charSequenceG : new SpannableString(charSequenceG);
            if (AbstractC2894ag3.b(za3.a.m, C0521Ez2.c)) {
                spannableString.setSpan(AbstractC1150Lb.a, 0, str3.length(), 33);
            }
            C8669wF1 c8669wF2 = za3.c;
            boolean z9 = (c8669wF2 == null || (c5454kF1 = c8669wF2.b) == null) ? false : c5454kF1.a;
            C7518ry1 c7518ry2 = za3.b;
            if (z9 && c7518ry2.f == null) {
                float fB = AbstractC5659l13.b(c7518ry2.c, textSize, gy3);
                if (!Float.isNaN(fB)) {
                    spannableString.setSpan(new C9504zN0(fB), 0, spannableString.length(), 33);
                }
            } else {
                BN0 bn0 = c7518ry2.f;
                bn0 = bn0 == null ? BN0.c : bn0;
                float fB2 = AbstractC5659l13.b(c7518ry2.c, textSize, gy3);
                if (!Float.isNaN(fB2)) {
                    int length = (spannableString.length() == 0 || AbstractC5868ln2.N(spannableString) == '\n') ? spannableString.length() + 1 : spannableString.length();
                    int i31 = bn0.b;
                    i2 = 0;
                    spannableString.setSpan(new CN0(fB2, length, (i31 & 1) > 0, (i31 & 16) > 0, bn0.a), 0, spannableString.length(), 33);
                }
                c8114uA2 = c7518ry2.d;
                if (c8114uA2 != null) {
                    long jM = Xa3.m(i2);
                    j = c8114uA2.a;
                    zA = C3298cB2.a(j, jM);
                    j2 = c8114uA2.b;
                    if ((zA || !C3298cB2.a(j2, Xa3.m(i2))) && !Xa3.n(j) && !Xa3.n(j2)) {
                        jB = C3298cB2.b(j);
                        if (C3566dB2.a(jB, 4294967296L)) {
                            fC = gy3.l0(j);
                        } else if (C3566dB2.a(jB, 8589934592L)) {
                            fC = C3298cB2.c(j) * textSize;
                        } else {
                            fC = 0.0f;
                        }
                        jB2 = C3298cB2.b(j2);
                        if (C3566dB2.a(jB2, 4294967296L)) {
                            fC2 = gy3.l0(j2);
                        } else if (C3566dB2.a(jB2, 8589934592L)) {
                            fC2 = C3298cB2.c(j2) * textSize;
                        } else {
                            fC2 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                    }
                }
                arrayList2 = new ArrayList(arrayList.size());
                size = arrayList.size();
                for (i3 = 0; i3 < size; i3++) {
                    obj = arrayList.get(i3);
                    Object obj2 = ((C0846Id) obj).a;
                    c7192qj4 = (C7192qj2) obj2;
                    if (c7192qj4.f != null && c7192qj4.d == null && c7192qj4.c == null) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3 || ((C7192qj2) obj2).e != null) {
                        arrayList2.add(obj);
                    }
                }
                c7192qj2 = za3.a;
                abstractC7442rg0 = c7192qj2.f;
                if (abstractC7442rg0 != null && c7192qj2.d == null && c7192qj2.c == null) {
                    z = false;
                } else {
                    z = true;
                }
                if (z && c7192qj2.e == null) {
                    c7192qj3 = null;
                } else {
                    c7192qj3 = new C7192qj2(0L, 0L, c7192qj2.c, c7192qj2.d, c7192qj2.e, abstractC7442rg0, null, 0L, null, null, null, 0L, null, null, 65475);
                }
                c4064f4 = new C4064f4(26, spannableString, c1253Mb);
                if (arrayList2.size() <= 1) {
                    size2 = arrayList2.size();
                    i4 = size2 * 2;
                    numArr = new Integer[i4];
                    for (i5 = 0; i5 < i4; i5++) {
                        numArr[i5] = 0;
                    }
                    size3 = arrayList2.size();
                    for (i6 = 0; i6 < size3; i6++) {
                        C0846Id c0846Id2 = (C0846Id) arrayList2.get(i6);
                        numArr[i6] = Integer.valueOf(c0846Id2.b);
                        numArr[i6 + size2] = Integer.valueOf(c0846Id2.c);
                    }
                    numArr2 = numArr;
                    if (numArr2.length > 1) {
                        Arrays.sort(numArr2);
                    }
                    if (i4 != 0) {
                        throw new NoSuchElementException("Array is empty.");
                    }
                    iIntValue = numArr[0].intValue();
                    i7 = 0;
                    while (i7 < i4) {
                        num = numArr[i7];
                        iIntValue2 = num.intValue();
                        if (iIntValue2 == iIntValue) {
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i9 = i4;
                            i10 = 1;
                        } else {
                            size4 = arrayList2.size();
                            i8 = 0;
                            while (i8 < size4) {
                                ArrayList arrayList4 = arrayList2;
                                C0846Id c0846Id3 = (C0846Id) arrayList2.get(i8);
                                Integer[] numArr4 = numArr;
                                i11 = c0846Id3.b;
                                int i32 = i4;
                                i12 = c0846Id3.c;
                                if (i11 == i12 && AbstractC1054Kd.c(iIntValue, iIntValue2, i11, i12)) {
                                    C7192qj2 c7192qj7 = (C7192qj2) c0846Id3.a;
                                    c7192qj3 = c7192qj3 != null ? c7192qj3.c(c7192qj7) : c7192qj7;
                                }
                                i8++;
                                arrayList2 = arrayList4;
                                numArr = numArr4;
                                i4 = i32;
                            }
                            arrayList3 = arrayList2;
                            numArr3 = numArr;
                            i9 = i4;
                            i10 = 1;
                            if (c7192qj3 != null) {
                                c4064f4.i(c7192qj3, Integer.valueOf(iIntValue), num);
                            }
                            iIntValue = iIntValue2;
                        }
                        i7 += i10;
                        c7192qj3 = c7192qj3;
                        arrayList2 = arrayList3;
                        numArr = numArr3;
                        i4 = i9;
                    }
                } else if (!arrayList2.isEmpty()) {
                    C7192qj2 c7192qj8 = (C7192qj2) ((C0846Id) arrayList2.get(0)).a;
                    c4064f4.i(c7192qj3 != null ? c7192qj3.c(c7192qj8) : c7192qj8, Integer.valueOf(((C0846Id) arrayList2.get(0)).b), Integer.valueOf(((C0846Id) arrayList2.get(0)).c));
                }
                size5 = arrayList.size();
                i13 = 0;
                z2 = false;
                while (i13 < size5) {
                    C0846Id c0846Id4 = (C0846Id) arrayList.get(i13);
                    i19 = c0846Id4.b;
                    if (i19 >= 0 || i19 >= spannableString.length() || (i21 = c0846Id4.c) <= i19 || i21 > spannableString.length()) {
                        i20 = size5;
                        spannable2 = spannableString;
                        gy2 = gy3;
                    } else {
                        C7192qj2 c7192qj9 = (C7192qj2) c0846Id4.a;
                        C5873lp c5873lp2 = c7192qj9.i;
                        int i33 = c0846Id4.b;
                        int i34 = c0846Id4.c;
                        if (c5873lp2 != null) {
                            spannableString.setSpan(new C6141mp(c5873lp2.a, 0), i33, i34, 33);
                        }
                        InterfaceC7578sA2 interfaceC7578sA3 = c7192qj9.a;
                        AbstractC5659l13.d(spannableString, interfaceC7578sA3.a(), i33, i34);
                        AbstractC8032tt abstractC8032ttB = interfaceC7578sA3.b();
                        float fC3 = interfaceC7578sA3.c();
                        if (abstractC8032ttB != null) {
                            if (abstractC8032ttB instanceof C0453Ei2) {
                                AbstractC5659l13.d(spannableString, ((C0453Ei2) abstractC8032ttB).a, i33, i34);
                            } else {
                                spannableString.setSpan(new A92((AbstractC9449z92) abstractC8032ttB, fC3), i33, i34, 33);
                            }
                        }
                        C0521Ez2 c0521Ez2 = c7192qj9.m;
                        if (c0521Ez2 != null) {
                            int i35 = c0521Ez2.a;
                            spannableString.setSpan(new C0625Fz2((i35 | 1) == i35, (i35 | 2) == i35), i33, i34, 33);
                        }
                        spannable2 = spannableString;
                        i20 = size5;
                        gy2 = gy3;
                        AbstractC5659l13.e(spannableString, c7192qj9.b, gy3, i33, i34);
                        String str4 = c7192qj9.g;
                        if (str4 != null) {
                            C8246ug0 c8246ug0 = new C8246ug0(str4, 0);
                            i22 = 33;
                            spannable2.setSpan(c8246ug0, i33, i34, 33);
                        } else {
                            i22 = 33;
                        }
                        C7846tA2 c7846tA3 = c7192qj9.j;
                        if (c7846tA3 != null) {
                            spannable2.setSpan(new ScaleXSpan(c7846tA3.a), i33, i34, i22);
                            spannable2.setSpan(new C6141mp(c7846tA3.b, 1), i33, i34, i22);
                        }
                        C9516zQ0 c9516zQ3 = c7192qj9.k;
                        if (c9516zQ3 != null) {
                            spannable2.setSpan(dq0.a(c9516zQ3), i33, i34, i22);
                        }
                        long j7 = c7192qj9.l;
                        if (j7 != 16) {
                            spannable2.setSpan(new BackgroundColorSpan(Qh3.n(j7)), i33, i34, 33);
                        }
                        B92 b92 = c7192qj9.n;
                        if (b92 != null) {
                            int iN = Qh3.n(b92.a);
                            long j8 = b92.b;
                            float fE = C1935Sp1.e(j8);
                            float f = C1935Sp1.f(j8);
                            float f2 = b92.c;
                            D92 d92 = new D92(iN, fE, f, f2 == 0.0f ? Float.MIN_VALUE : f2);
                            i23 = 33;
                            spannable2.setSpan(d92, i33, i34, 33);
                        } else {
                            i23 = 33;
                        }
                        AbstractC3525d30 abstractC3525d30 = c7192qj9.p;
                        if (abstractC3525d30 != null) {
                            spannable2.setSpan(new C3792e30(abstractC3525d30), i33, i34, i23);
                        }
                        long j9 = c7192qj9.h;
                        if (C3566dB2.a(C3298cB2.b(j9), 4294967296L) || C3566dB2.a(C3298cB2.b(j9), 8589934592L)) {
                            z2 = true;
                        }
                    }
                    i13++;
                    gy3 = gy2;
                    spannableString = spannable2;
                    size5 = i20;
                }
                spannable = spannableString;
                GY gy4 = gy3;
                if (z2) {
                    size6 = arrayList.size();
                    i15 = 0;
                    while (i15 < size6) {
                        C0846Id c0846Id5 = (C0846Id) arrayList.get(i15);
                        i16 = c0846Id5.b;
                        C7192qj2 c7192qj10 = (C7192qj2) c0846Id5.a;
                        if (i16 < 0 && i16 < spannable.length() && (i18 = c0846Id5.c) > i16) {
                            if (i18 > spannable.length()) {
                                i17 = 1;
                            } else {
                                long j10 = c7192qj10.h;
                                long jB4 = C3298cB2.b(j10);
                                Object c6017mM0 = C3566dB2.a(jB4, 4294967296L) ? new C6017mM0(gy4.l0(j10)) : C3566dB2.a(jB4, 8589934592L) ? new C5749lM0(C3298cB2.c(j10)) : null;
                                if (c6017mM0 != null) {
                                    spannable.setSpan(c6017mM0, i16, i18, 33);
                                }
                            }
                            i15 += i17;
                        }
                        i15 += i17;
                    }
                }
                if (list3.size() > 0) {
                    C0846Id c0846Id6 = (C0846Id) list3.get(0);
                    AbstractC9355yo2.m(c0846Id6.a);
                    for (Object obj3 : spannable.getSpans(c0846Id6.b, c0846Id6.c, C4657hG2.class)) {
                        spannable.removeSpan((C4657hG2) obj3);
                    }
                    throw null;
                }
                c1357Nb = this;
                charSequenceG = spannable;
            }
            i2 = 0;
            c8114uA2 = c7518ry2.d;
            if (c8114uA2 != null) {
                long jM2 = Xa3.m(i2);
                j = c8114uA2.a;
                zA = C3298cB2.a(j, jM2);
                j2 = c8114uA2.b;
                if (zA) {
                    jB = C3298cB2.b(j);
                    if (C3566dB2.a(jB, 4294967296L)) {
                        fC = gy3.l0(j);
                    } else if (C3566dB2.a(jB, 8589934592L)) {
                        fC = C3298cB2.c(j) * textSize;
                    } else {
                        fC = 0.0f;
                    }
                    jB2 = C3298cB2.b(j2);
                    if (C3566dB2.a(jB2, 4294967296L)) {
                        fC2 = gy3.l0(j2);
                    } else if (C3566dB2.a(jB2, 8589934592L)) {
                        fC2 = C3298cB2.c(j2) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                } else {
                    jB = C3298cB2.b(j);
                    if (C3566dB2.a(jB, 4294967296L)) {
                        fC = gy3.l0(j);
                    } else if (C3566dB2.a(jB, 8589934592L)) {
                        fC = C3298cB2.c(j) * textSize;
                    } else {
                        fC = 0.0f;
                    }
                    jB2 = C3298cB2.b(j2);
                    if (C3566dB2.a(jB2, 4294967296L)) {
                        fC2 = gy3.l0(j2);
                    } else if (C3566dB2.a(jB2, 8589934592L)) {
                        fC2 = C3298cB2.c(j2) * textSize;
                    } else {
                        fC2 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC), (int) Math.ceil(fC2)), 0, spannableString.length(), 33);
                }
            }
            arrayList2 = new ArrayList(arrayList.size());
            size = arrayList.size();
            while (i3 < size) {
                obj = arrayList.get(i3);
                Object obj4 = ((C0846Id) obj).a;
                c7192qj4 = (C7192qj2) obj4;
                if (c7192qj4.f != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (z3) {
                    arrayList2.add(obj);
                } else {
                    arrayList2.add(obj);
                }
            }
            c7192qj2 = za3.a;
            abstractC7442rg0 = c7192qj2.f;
            if (abstractC7442rg0 != null) {
                z = true;
            } else {
                z = true;
            }
            if (z) {
                c7192qj3 = new C7192qj2(0L, 0L, c7192qj2.c, c7192qj2.d, c7192qj2.e, abstractC7442rg0, null, 0L, null, null, null, 0L, null, null, 65475);
            } else {
                c7192qj3 = new C7192qj2(0L, 0L, c7192qj2.c, c7192qj2.d, c7192qj2.e, abstractC7442rg0, null, 0L, null, null, null, 0L, null, null, 65475);
            }
            c4064f4 = new C4064f4(26, spannableString, c1253Mb);
            if (arrayList2.size() <= 1) {
                size2 = arrayList2.size();
                i4 = size2 * 2;
                numArr = new Integer[i4];
                while (i5 < i4) {
                    numArr[i5] = 0;
                }
                size3 = arrayList2.size();
                while (i6 < size3) {
                    C0846Id c0846Id7 = (C0846Id) arrayList2.get(i6);
                    numArr[i6] = Integer.valueOf(c0846Id7.b);
                    numArr[i6 + size2] = Integer.valueOf(c0846Id7.c);
                }
                numArr2 = numArr;
                if (numArr2.length > 1) {
                    Arrays.sort(numArr2);
                }
                if (i4 != 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                iIntValue = numArr[0].intValue();
                i7 = 0;
                while (i7 < i4) {
                    num = numArr[i7];
                    iIntValue2 = num.intValue();
                    if (iIntValue2 == iIntValue) {
                        arrayList3 = arrayList2;
                        numArr3 = numArr;
                        i9 = i4;
                        i10 = 1;
                    } else {
                        size4 = arrayList2.size();
                        i8 = 0;
                        while (i8 < size4) {
                            ArrayList arrayList5 = arrayList2;
                            C0846Id c0846Id8 = (C0846Id) arrayList2.get(i8);
                            Integer[] numArr5 = numArr;
                            i11 = c0846Id8.b;
                            int i36 = i4;
                            i12 = c0846Id8.c;
                            if (i11 == i12) {
                            }
                            i8++;
                            arrayList2 = arrayList5;
                            numArr = numArr5;
                            i4 = i36;
                        }
                        arrayList3 = arrayList2;
                        numArr3 = numArr;
                        i9 = i4;
                        i10 = 1;
                        if (c7192qj3 != null) {
                            c4064f4.i(c7192qj3, Integer.valueOf(iIntValue), num);
                        }
                        iIntValue = iIntValue2;
                    }
                    i7 += i10;
                    c7192qj3 = c7192qj3;
                    arrayList2 = arrayList3;
                    numArr = numArr3;
                    i4 = i9;
                }
            } else if (!arrayList2.isEmpty()) {
                C7192qj2 c7192qj11 = (C7192qj2) ((C0846Id) arrayList2.get(0)).a;
                c4064f4.i(c7192qj3 != null ? c7192qj3.c(c7192qj11) : c7192qj11, Integer.valueOf(((C0846Id) arrayList2.get(0)).b), Integer.valueOf(((C0846Id) arrayList2.get(0)).c));
            }
            size5 = arrayList.size();
            i13 = 0;
            z2 = false;
            while (i13 < size5) {
                C0846Id c0846Id9 = (C0846Id) arrayList.get(i13);
                i19 = c0846Id9.b;
                if (i19 >= 0) {
                    i20 = size5;
                    spannable2 = spannableString;
                    gy2 = gy3;
                } else {
                    i20 = size5;
                    spannable2 = spannableString;
                    gy2 = gy3;
                }
                i13++;
                gy3 = gy2;
                spannableString = spannable2;
                size5 = i20;
            }
            spannable = spannableString;
            GY gy5 = gy3;
            if (z2) {
                size6 = arrayList.size();
                i15 = 0;
                while (i15 < size6) {
                    C0846Id c0846Id10 = (C0846Id) arrayList.get(i15);
                    i16 = c0846Id10.b;
                    C7192qj2 c7192qj12 = (C7192qj2) c0846Id10.a;
                    i17 = i16 < 0 ? 1 : 1;
                    i15 += i17;
                }
            }
            if (list3.size() > 0) {
                C0846Id c0846Id11 = (C0846Id) list3.get(0);
                AbstractC9355yo2.m(c0846Id11.a);
                while (i14 < r2) {
                    spannable.removeSpan((C4657hG2) obj3);
                }
                throw null;
            }
            c1357Nb = this;
            charSequenceG = spannable;
        }
        c1357Nb.h = charSequenceG;
        c1357Nb.i = new C8948xI0(charSequenceG, c1357Nb.g, c1357Nb.l);
    }

    @Override // defpackage.InterfaceC6983py1
    public final float a() {
        C8948xI0 c8948xI0 = this.i;
        if (!Float.isNaN(c8948xI0.e)) {
            return c8948xI0.e;
        }
        TextPaint textPaint = c8948xI0.b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = c8948xI0.a;
        lineInstance.setText(new RD(charSequence.length(), charSequence));
        PriorityQueue<C5911ly1> priorityQueue = new PriorityQueue(10, new C6876pa(3));
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new C5911ly1(Integer.valueOf(i), Integer.valueOf(next)));
            } else {
                C5911ly1 c5911ly1 = (C5911ly1) priorityQueue.peek();
                if (c5911ly1 != null && ((Number) c5911ly1.P).intValue() - ((Number) c5911ly1.O).intValue() < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new C5911ly1(Integer.valueOf(i), Integer.valueOf(next)));
                }
            }
            i = next;
        }
        float fMax = 0.0f;
        for (C5911ly1 c5911ly2 : priorityQueue) {
            fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence, ((Number) c5911ly2.O).intValue(), ((Number) c5911ly2.P).intValue(), textPaint));
        }
        c8948xI0.e = fMax;
        return fMax;
    }

    @Override // defpackage.InterfaceC6983py1
    public final boolean d() {
        C2231Vl1 c2231Vl1 = this.j;
        if (!(c2231Vl1 != null ? c2231Vl1.q() : false)) {
            if (this.k || !AbstractC6612oa3.a(this.b)) {
                return false;
            }
            C6666om0 c6666om0 = C8087u50.a;
            C6666om0 c6666om1 = C8087u50.a;
            InterfaceC2232Vl2 interfaceC2232Vl2F = (InterfaceC2232Vl2) c6666om1.P;
            if (interfaceC2232Vl2F == null) {
                if (C6748p50.c()) {
                    interfaceC2232Vl2F = c6666om1.F();
                    c6666om1.P = interfaceC2232Vl2F;
                } else {
                    interfaceC2232Vl2F = D03.a;
                }
            }
            if (!((Boolean) interfaceC2232Vl2F.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC6983py1
    public final float i() {
        return this.i.b();
    }
}
