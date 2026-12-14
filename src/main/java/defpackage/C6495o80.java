package defpackage;

import android.util.Pair;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: o80, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6495o80 {
    public static final Pattern c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final Pattern d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final Pattern e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final ArrayList f;
    public final ArrayList a;
    public final ByteOrder b;

    static {
        C5959m80 c5959m80 = new C5959m80(0);
        c5959m80.b = 0;
        f = Collections.list(c5959m80);
    }

    public C6495o80(ByteOrder byteOrder) {
        C5959m80 c5959m80 = new C5959m80(1);
        c5959m80.b = 0;
        this.a = Collections.list(c5959m80);
        this.b = byteOrder;
    }

    public static Pair a(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairA = a(strArrSplit[0]);
            if (((Integer) pairA.first).intValue() == 2) {
                return pairA;
            }
            for (int i = 1; i < strArrSplit.length; i++) {
                Pair pairA2 = a(strArrSplit[i]);
                int iIntValue = (((Integer) pairA2.first).equals(pairA.first) || ((Integer) pairA2.second).equals(pairA.first)) ? ((Integer) pairA.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairA.second).intValue() == -1 || !(((Integer) pairA2.first).equals(pairA.second) || ((Integer) pairA2.second).equals(pairA.second))) ? -1 : ((Integer) pairA.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (iIntValue == -1) {
                    pairA = new Pair(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairA = new Pair(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairA;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    if (j < 0 || j > 65535) {
                        return j < 0 ? new Pair(9, -1) : new Pair(4, -1);
                    }
                    return new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return new Pair(12, -1);
                }
            } catch (NumberFormatException unused2) {
                return new Pair(2, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public final void b(String str, String str2, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsKey(str)) {
                return;
            }
        }
        c(str, str2, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:103:0x02df A[LOOP:10: B:101:0x02dc->B:103:0x02df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0302 A[LOOP:11: B:105:0x0300->B:106:0x0302, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x031c  */
    /* JADX WARN: Code duplicated, block: B:109:0x033e  */
    /* JADX WARN: Code duplicated, block: B:111:0x034f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0370  */
    /* JADX WARN: Code duplicated, block: B:61:0x0149  */
    /* JADX WARN: Code duplicated, block: B:64:0x0154 A[LOOP:1: B:62:0x0151->B:64:0x0154, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0177 A[LOOP:2: B:66:0x0175->B:67:0x0177, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x0191  */
    /* JADX WARN: Code duplicated, block: B:72:0x019c A[LOOP:3: B:70:0x0199->B:72:0x019c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x01dc A[LOOP:4: B:74:0x01da->B:75:0x01dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:82:0x020b A[LOOP:5: B:80:0x0208->B:82:0x020b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x022f A[LOOP:6: B:84:0x022d->B:85:0x022f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0244  */
    /* JADX WARN: Code duplicated, block: B:90:0x0250 A[LOOP:7: B:88:0x024d->B:90:0x0250, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x028e A[LOOP:8: B:92:0x028c->B:93:0x028e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:98:0x02b9 A[LOOP:9: B:96:0x02b6->B:98:0x02b9, LOOP_END] */
    public final void c(String str, String str2, List list) {
        char c2;
        int i;
        int i2;
        String str3;
        ByteOrder byteOrder;
        C5691l80 c5691l80;
        String[] strArrSplit;
        int length;
        int[] iArr;
        int i3;
        ByteBuffer byteBufferWrap;
        int i4;
        String[] strArrSplit2;
        long[] jArr;
        int i5;
        int i6;
        String[] strArrSplit3;
        int length2;
        C6222n70[] c6222n70Arr;
        int i7;
        ByteBuffer byteBufferWrap2;
        int i8;
        String[] strArrSplit4;
        int length3;
        int[] iArr2;
        int i9;
        ByteBuffer byteBufferWrap3;
        int i10;
        String[] strArrSplit5;
        int length4;
        C6222n70[] c6222n70Arr2;
        int i11;
        C6222n70[] c6222n70Arr3;
        ByteBuffer byteBufferWrap4;
        int i12;
        String[] strArrSplit6;
        int length5;
        double[] dArr;
        int i13;
        ByteBuffer byteBufferWrap5;
        int i14;
        String str4 = str;
        String strReplaceAll = str2;
        int i15 = 0;
        int i16 = 1;
        if (("DateTime".equals(str4) || "DateTimeOriginal".equals(str4) || "DateTimeDigitized".equals(str4)) && strReplaceAll != null) {
            boolean zFind = d.matcher(strReplaceAll).find();
            boolean zFind2 = e.matcher(strReplaceAll).find();
            if (str2.length() != 19) {
                return;
            }
            if (!zFind && !zFind2) {
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str4)) {
            str4 = "PhotographicSensitivity";
        }
        char c3 = 3;
        int i17 = 2;
        if (strReplaceAll != null && C6763p80.e.contains(str4)) {
            if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = c.matcher(strReplaceAll);
                if (!matcher.find()) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                String strGroup = matcher.group(1);
                strGroup.getClass();
                sb.append(Integer.parseInt(strGroup));
                sb.append("/1,");
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                sb.append(Integer.parseInt(strGroup2));
                sb.append("/1,");
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                sb.append(Integer.parseInt(strGroup3));
                sb.append("/1");
                strReplaceAll = sb.toString();
            } else {
                try {
                    strReplaceAll = ((long) (Double.parseDouble(strReplaceAll) * 10000.0d)) + "/10000";
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        }
        int i18 = 0;
        while (true) {
            C8906x80[] c8906x80Arr = C6763p80.c;
            if (i18 >= 4) {
                return;
            }
            C8906x80 c8906x80 = (C8906x80) ((HashMap) f.get(i18)).get(str4);
            if (c8906x80 == null) {
                c2 = c3;
                i = i17;
                i2 = i15;
            } else {
                if (strReplaceAll != null) {
                    Pair pairA = a(strReplaceAll);
                    int iIntValue = ((Integer) pairA.first).intValue();
                    int i19 = -1;
                    int i20 = c8906x80.c;
                    if (i20 != iIntValue && i20 != ((Integer) pairA.second).intValue()) {
                        int i21 = c8906x80.d;
                        if (i21 != -1 && (i21 == ((Integer) pairA.first).intValue() || i21 == ((Integer) pairA.second).intValue())) {
                            i20 = i21;
                        } else if (i20 == i16 || i20 == 7 || i20 == i17) {
                        }
                        str3 = "/";
                        byteOrder = this.b;
                        switch (i20) {
                            case 1:
                                c2 = c3;
                                i = i17;
                                Map map = (Map) list.get(i18);
                                Charset charset = C5691l80.d;
                                i16 = 1;
                                if (strReplaceAll.length() == 1) {
                                    i2 = 0;
                                    if (strReplaceAll.charAt(0) < '0') {
                                    }
                                    map.put(str4, c5691l80);
                                } else {
                                    i2 = 0;
                                }
                                byte[] bytes = strReplaceAll.getBytes(C5691l80.d);
                                c5691l80 = new C5691l80(bytes, 1, bytes.length);
                                map.put(str4, c5691l80);
                                break;
                            case 2:
                            case 7:
                                c2 = c3;
                                Map map2 = (Map) list.get(i18);
                                Charset charset2 = C5691l80.d;
                                byte[] bytes2 = strReplaceAll.concat("\u0000").getBytes(C5691l80.d);
                                i = 2;
                                map2.put(str4, new C5691l80(bytes2, 2, bytes2.length));
                                i2 = 0;
                                i16 = 1;
                                break;
                            case 3:
                                strArrSplit = strReplaceAll.split(",", -1);
                                length = strArrSplit.length;
                                iArr = new int[length];
                                for (i3 = 0; i3 < strArrSplit.length; i3++) {
                                    iArr[i3] = Integer.parseInt(strArrSplit[i3]);
                                }
                                Map map3 = (Map) list.get(i18);
                                byteBufferWrap = ByteBuffer.wrap(new byte[C5691l80.f[3] * length]);
                                byteBufferWrap.order(byteOrder);
                                for (i4 = 0; i4 < length; i4++) {
                                    byteBufferWrap.putShort((short) iArr[i4]);
                                }
                                c2 = 3;
                                map3.put(str4, new C5691l80(byteBufferWrap.array(), 3, length));
                                i2 = 0;
                                i16 = 1;
                                i = 2;
                                break;
                            case 4:
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                for (i5 = 0; i5 < strArrSplit2.length; i5++) {
                                    jArr[i5] = Long.parseLong(strArrSplit2[i5]);
                                }
                                ((Map) list.get(i18)).put(str4, C5691l80.b(jArr, byteOrder));
                                i2 = 0;
                                i16 = 1;
                                c2 = 3;
                                i = 2;
                                break;
                            case 5:
                                i6 = -1;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit3.length;
                                c6222n70Arr = new C6222n70[length2];
                                i7 = 0;
                                while (i7 < strArrSplit3.length) {
                                    String[] strArrSplit7 = strArrSplit3[i7].split(str3, i6);
                                    c6222n70Arr[i7] = new C6222n70((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[1]));
                                    i7++;
                                    i6 = -1;
                                    str3 = str3;
                                }
                                Map map4 = (Map) list.get(i18);
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[C5691l80.f[5] * length2]);
                                byteBufferWrap2.order(byteOrder);
                                for (i8 = 0; i8 < length2; i8++) {
                                    C6222n70 c6222n70 = c6222n70Arr[i8];
                                    byteBufferWrap2.putInt((int) c6222n70.b);
                                    byteBufferWrap2.putInt((int) c6222n70.c);
                                }
                                map4.put(str4, new C5691l80(byteBufferWrap2.array(), 5, length2));
                                i2 = 0;
                                i16 = 1;
                                c2 = 3;
                                i = 2;
                                break;
                            case 9:
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit4.length;
                                iArr2 = new int[length3];
                                for (i9 = 0; i9 < strArrSplit4.length; i9++) {
                                    iArr2[i9] = Integer.parseInt(strArrSplit4[i9]);
                                }
                                Map map5 = (Map) list.get(i18);
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[C5691l80.f[9] * length3]);
                                byteBufferWrap3.order(byteOrder);
                                for (i10 = 0; i10 < length3; i10++) {
                                    byteBufferWrap3.putInt(iArr2[i10]);
                                }
                                map5.put(str4, new C5691l80(byteBufferWrap3.array(), 9, length3));
                                i2 = 0;
                                i16 = 1;
                                c2 = 3;
                                i = 2;
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length4 = strArrSplit5.length;
                                c6222n70Arr2 = new C6222n70[length4];
                                i11 = i15;
                                while (i11 < strArrSplit5.length) {
                                    String[] strArrSplit8 = strArrSplit5[i11].split("/", i19);
                                    C6222n70[] c6222n70Arr4 = c6222n70Arr2;
                                    c6222n70Arr4[i11] = new C6222n70((long) Double.parseDouble(strArrSplit8[i15]), (long) Double.parseDouble(strArrSplit8[i16]));
                                    i11++;
                                    i16 = 1;
                                    c6222n70Arr2 = c6222n70Arr4;
                                    i15 = 0;
                                    i19 = -1;
                                }
                                c6222n70Arr3 = c6222n70Arr2;
                                Map map6 = (Map) list.get(i18);
                                byteBufferWrap4 = ByteBuffer.wrap(new byte[C5691l80.f[10] * length4]);
                                byteBufferWrap4.order(byteOrder);
                                for (i12 = 0; i12 < length4; i12++) {
                                    C6222n70 c6222n71 = c6222n70Arr3[i12];
                                    byteBufferWrap4.putInt((int) c6222n71.b);
                                    byteBufferWrap4.putInt((int) c6222n71.c);
                                }
                                map6.put(str4, new C5691l80(byteBufferWrap4.array(), 10, length4));
                                i2 = 0;
                                i16 = 1;
                                c2 = 3;
                                i = 2;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length5 = strArrSplit6.length;
                                dArr = new double[length5];
                                for (i13 = i15; i13 < strArrSplit6.length; i13 += i16) {
                                    dArr[i13] = Double.parseDouble(strArrSplit6[i13]);
                                }
                                Map map7 = (Map) list.get(i18);
                                byteBufferWrap5 = ByteBuffer.wrap(new byte[C5691l80.f[12] * length5]);
                                byteBufferWrap5.order(byteOrder);
                                for (i14 = i15; i14 < length5; i14 += i16) {
                                    byteBufferWrap5.putDouble(dArr[i14]);
                                }
                                map7.put(str4, new C5691l80(byteBufferWrap5.array(), 12, length5));
                                c2 = 3;
                                i = 2;
                                i2 = i15;
                                break;
                        }
                    } else {
                        str3 = "/";
                        byteOrder = this.b;
                        switch (i20) {
                            case 1:
                                c2 = c3;
                                i = i17;
                                Map map8 = (Map) list.get(i18);
                                Charset charset3 = C5691l80.d;
                                i16 = 1;
                                if (strReplaceAll.length() == 1) {
                                    i2 = 0;
                                    if (strReplaceAll.charAt(0) < '0' && strReplaceAll.charAt(0) <= '1') {
                                        c5691l80 = new C5691l80(new byte[]{(byte) (strReplaceAll.charAt(0) - '0')}, 1, 1);
                                    }
                                    map8.put(str4, c5691l80);
                                } else {
                                    i2 = 0;
                                }
                                byte[] bytes3 = strReplaceAll.getBytes(C5691l80.d);
                                c5691l80 = new C5691l80(bytes3, 1, bytes3.length);
                                map8.put(str4, c5691l80);
                                break;
                            case 2:
                            case 7:
                                c2 = c3;
                                Map map9 = (Map) list.get(i18);
                                Charset charset4 = C5691l80.d;
                                byte[] bytes4 = strReplaceAll.concat("\u0000").getBytes(C5691l80.d);
                                i = 2;
                                map9.put(str4, new C5691l80(bytes4, 2, bytes4.length));
                                i2 = 0;
                                i16 = 1;
                                break;
                            case 3:
                                strArrSplit = strReplaceAll.split(",", -1);
                                length = strArrSplit.length;
                                iArr = new int[length];
                                while (i3 < strArrSplit.length) {
                                    iArr[i3] = Integer.parseInt(strArrSplit[i3]);
                                }
                                Map map10 = (Map) list.get(i18);
                                byteBufferWrap = ByteBuffer.wrap(new byte[C5691l80.f[3] * length]);
                                byteBufferWrap.order(byteOrder);
                                while (i4 < length) {
                                    byteBufferWrap.putShort((short) iArr[i4]);
                                }
                                c2 = 3;
                                map10.put(str4, new C5691l80(byteBufferWrap.array(), 3, length));
                                i2 = 0;
                                i16 = 1;
                                i = 2;
                                break;
                            case 4:
                                strArrSplit2 = strReplaceAll.split(",", -1);
                                jArr = new long[strArrSplit2.length];
                                while (i5 < strArrSplit2.length) {
                                    jArr[i5] = Long.parseLong(strArrSplit2[i5]);
                                }
                                ((Map) list.get(i18)).put(str4, C5691l80.b(jArr, byteOrder));
                                i2 = 0;
                                i16 = 1;
                                c2 = 3;
                                i = 2;
                                break;
                            case 5:
                                i6 = -1;
                                strArrSplit3 = strReplaceAll.split(",", -1);
                                length2 = strArrSplit3.length;
                                c6222n70Arr = new C6222n70[length2];
                                i7 = 0;
                                while (i7 < strArrSplit3.length) {
                                    String[] strArrSplit9 = strArrSplit3[i7].split(str3, i6);
                                    c6222n70Arr[i7] = new C6222n70((long) Double.parseDouble(strArrSplit9[0]), (long) Double.parseDouble(strArrSplit9[1]));
                                    i7++;
                                    i6 = -1;
                                    str3 = str3;
                                }
                                Map map11 = (Map) list.get(i18);
                                byteBufferWrap2 = ByteBuffer.wrap(new byte[C5691l80.f[5] * length2]);
                                byteBufferWrap2.order(byteOrder);
                                while (i8 < length2) {
                                    C6222n70 c6222n72 = c6222n70Arr[i8];
                                    byteBufferWrap2.putInt((int) c6222n72.b);
                                    byteBufferWrap2.putInt((int) c6222n72.c);
                                }
                                map11.put(str4, new C5691l80(byteBufferWrap2.array(), 5, length2));
                                i2 = 0;
                                i16 = 1;
                                c2 = 3;
                                i = 2;
                                break;
                            case 9:
                                strArrSplit4 = strReplaceAll.split(",", -1);
                                length3 = strArrSplit4.length;
                                iArr2 = new int[length3];
                                while (i9 < strArrSplit4.length) {
                                    iArr2[i9] = Integer.parseInt(strArrSplit4[i9]);
                                }
                                Map map12 = (Map) list.get(i18);
                                byteBufferWrap3 = ByteBuffer.wrap(new byte[C5691l80.f[9] * length3]);
                                byteBufferWrap3.order(byteOrder);
                                while (i10 < length3) {
                                    byteBufferWrap3.putInt(iArr2[i10]);
                                }
                                map12.put(str4, new C5691l80(byteBufferWrap3.array(), 9, length3));
                                i2 = 0;
                                i16 = 1;
                                c2 = 3;
                                i = 2;
                                break;
                            case 10:
                                strArrSplit5 = strReplaceAll.split(",", -1);
                                length4 = strArrSplit5.length;
                                c6222n70Arr2 = new C6222n70[length4];
                                i11 = i15;
                                while (i11 < strArrSplit5.length) {
                                    String[] strArrSplit10 = strArrSplit5[i11].split("/", i19);
                                    C6222n70[] c6222n70Arr5 = c6222n70Arr2;
                                    c6222n70Arr5[i11] = new C6222n70((long) Double.parseDouble(strArrSplit10[i15]), (long) Double.parseDouble(strArrSplit10[i16]));
                                    i11++;
                                    i16 = 1;
                                    c6222n70Arr2 = c6222n70Arr5;
                                    i15 = 0;
                                    i19 = -1;
                                }
                                c6222n70Arr3 = c6222n70Arr2;
                                Map map13 = (Map) list.get(i18);
                                byteBufferWrap4 = ByteBuffer.wrap(new byte[C5691l80.f[10] * length4]);
                                byteBufferWrap4.order(byteOrder);
                                while (i12 < length4) {
                                    C6222n70 c6222n73 = c6222n70Arr3[i12];
                                    byteBufferWrap4.putInt((int) c6222n73.b);
                                    byteBufferWrap4.putInt((int) c6222n73.c);
                                }
                                map13.put(str4, new C5691l80(byteBufferWrap4.array(), 10, length4));
                                i2 = 0;
                                i16 = 1;
                                c2 = 3;
                                i = 2;
                                break;
                            case 12:
                                strArrSplit6 = strReplaceAll.split(",", -1);
                                length5 = strArrSplit6.length;
                                dArr = new double[length5];
                                while (i13 < strArrSplit6.length) {
                                    dArr[i13] = Double.parseDouble(strArrSplit6[i13]);
                                }
                                Map map14 = (Map) list.get(i18);
                                byteBufferWrap5 = ByteBuffer.wrap(new byte[C5691l80.f[12] * length5]);
                                byteBufferWrap5.order(byteOrder);
                                while (i14 < length5) {
                                    byteBufferWrap5.putDouble(dArr[i14]);
                                }
                                map14.put(str4, new C5691l80(byteBufferWrap5.array(), 12, length5));
                                c2 = 3;
                                i = 2;
                                i2 = i15;
                                break;
                        }
                    }
                } else {
                    ((Map) list.get(i18)).remove(str4);
                }
                c2 = c3;
                i = i17;
                i2 = i15;
            }
            i18 += i16;
            i15 = i2;
            i16 = i16;
            c3 = c2;
            i17 = i;
        }
    }

    public final void d(int i) {
        int i2;
        if (i == 0) {
            i2 = 1;
        } else if (i == 90) {
            i2 = 6;
        } else if (i != 180) {
            i2 = i != 270 ? 0 : 8;
        } else {
            i2 = 3;
        }
        c("Orientation", String.valueOf(i2), this.a);
    }
}
