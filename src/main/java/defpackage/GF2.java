package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class GF2 {
    public final double[] a;
    public final HashMap b;
    public final int c;
    public final double d;

    public GF2(ArrayList arrayList) {
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i = 0; i < size; i++) {
            dArr[i] = ((Number) ((C5911ly1) arrayList.get(i)).P).doubleValue();
        }
        this.a = dArr;
        this.b = new HashMap(arrayList.size() * 2);
        int size2 = arrayList.size();
        int length = 1;
        double dDoubleValue = Double.MAX_VALUE;
        for (int i2 = 4; i2 < size2; i2++) {
            String str = (String) ((C5911ly1) arrayList.get(i2)).O;
            this.b.put(str, Integer.valueOf(i2));
            length = str.length() > length ? str.length() : length;
            if (((Number) ((C5911ly1) arrayList.get(i2)).P).doubleValue() < dDoubleValue) {
                dDoubleValue = ((Number) ((C5911ly1) arrayList.get(i2)).P).doubleValue();
            }
        }
        this.c = length;
        this.d = dDoubleValue - 10.0d;
    }

    public final int[] a(String str) {
        String strQ;
        byte type;
        Integer num;
        Integer num2;
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt == 8203 || cCharAt == 8204 || cCharAt == 8205) {
                cCharAt = ' ';
            }
            sb.append(cCharAt);
        }
        C8893x52 c8893x52 = FF2.a;
        String string = sb.toString();
        if (string.length() == 0) {
            strQ = "";
        } else {
            String strNormalize = Normalizer.normalize(string, Normalizer.Form.NFC);
            StringBuilder sb2 = new StringBuilder(strNormalize.length());
            int iCharCount = 0;
            while (iCharCount < strNormalize.length()) {
                int iCodePointAt = strNormalize.codePointAt(iCharCount);
                iCharCount += Character.charCount(iCodePointAt);
                if (65 <= iCodePointAt && iCodePointAt < 91) {
                    sb2.append((char) (iCodePointAt + 32));
                } else if (iCodePointAt != 39 && iCodePointAt != 8217) {
                    if (FF2.a.O.containsKey(Integer.valueOf(iCodePointAt)) || (type = (byte) Character.getType(iCodePointAt)) == 23 || type == 20 || type == 21 || type == 22 || type == 29 || type == 30 || type == 24) {
                        sb2.append(' ');
                    } else {
                        sb2.appendCodePoint(iCodePointAt);
                    }
                }
            }
            List listD0 = AbstractC5868ln2.d0(sb2, new char[]{' '}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD0) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            strQ = AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
        }
        String strNormalize2 = Normalizer.normalize(strQ, Normalizer.Form.NFKC);
        String strConcat = strNormalize2.length() != 0 ? "▁".concat(strNormalize2.replace(' ', (char) 9601)) : "";
        if (strConcat.length() == 0) {
            return new int[0];
        }
        int[] array = strConcat.codePoints().toArray();
        int length2 = array.length;
        int i2 = length2 + 1;
        double[] dArr = new double[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            dArr[i3] = Double.NEGATIVE_INFINITY;
        }
        int[] iArr = new int[i2];
        int[] iArr2 = new int[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            iArr2[i4] = -1;
        }
        dArr[0] = 0.0d;
        if (1 <= length2) {
            int i5 = 1;
            while (true) {
                for (int iMin = Math.min(this.c, i5); iMin >= 1; iMin--) {
                    int i6 = i5 - iMin;
                    if (dArr[i6] != Double.NEGATIVE_INFINITY && (num2 = (Integer) this.b.get(new String(array, i6, iMin))) != null) {
                        double d = dArr[i6] + this.a[num2.intValue()];
                        if (d > dArr[i5]) {
                            dArr[i5] = d;
                            iArr[i5] = i6;
                            iArr2[i5] = num2.intValue();
                        }
                    }
                }
                if (dArr[i5] == Double.NEGATIVE_INFINITY) {
                    int i7 = i5 - 1;
                    dArr[i5] = dArr[i7] + this.d;
                    iArr[i5] = i7;
                    iArr2[i5] = 3;
                }
                if (i5 == length2) {
                    break;
                }
                i5++;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        while (length2 > 0) {
            arrayList2.add(Integer.valueOf(iArr2[length2]));
            length2 = iArr[length2];
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size = arrayList2.size() - 1;
        if (size >= 0) {
            while (true) {
                int i8 = size - 1;
                int iIntValue = ((Number) arrayList2.get(size)).intValue();
                if (iIntValue != 3 || !(!arrayList3.isEmpty()) || (num = (Integer) AbstractC1329Mu.d(arrayList3, 1)) == null || num.intValue() != 3) {
                    arrayList3.add(Integer.valueOf(iIntValue));
                }
                if (i8 < 0) {
                    break;
                }
                size = i8;
            }
        }
        return AbstractC6552oM.p0(arrayList3);
    }
}
