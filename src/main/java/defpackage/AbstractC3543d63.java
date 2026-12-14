package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: d63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3543d63 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static byte[] a(FZ[] fzArr, byte[] bArr) throws IOException {
        int length = 0;
        for (FZ fz : fzArr) {
            length += ((((fz.g * 2) + 7) & (-8)) / 8) + (fz.e * 2) + b(fz.a, fz.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + fz.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, AbstractC4346g63.c)) {
            for (FZ fz2 : fzArr) {
                l(byteArrayOutputStream, fz2, b(fz2.a, fz2.b, bArr));
                n(byteArrayOutputStream, fz2);
                int[] iArr = fz2.h;
                int length2 = iArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length2) {
                    int i3 = iArr[i];
                    A63.m(byteArrayOutputStream, i3 - i2);
                    i++;
                    i2 = i3;
                }
                m(byteArrayOutputStream, fz2);
            }
        } else {
            for (FZ fz3 : fzArr) {
                l(byteArrayOutputStream, fz3, b(fz3.a, fz3.b, bArr));
            }
            for (FZ fz4 : fzArr) {
                n(byteArrayOutputStream, fz4);
                int[] iArr2 = fz4.h;
                int length3 = iArr2.length;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length3) {
                    int i6 = iArr2[i4];
                    A63.m(byteArrayOutputStream, i6 - i5);
                    i4++;
                    i5 = i6;
                }
                m(byteArrayOutputStream, fz4);
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String b(String str, String str2, byte[] bArr) {
        byte[] bArr2 = AbstractC4346g63.e;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = AbstractC4346g63.d;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            return ":".equals(obj) ? str2.replace("!", ":") : str2;
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return NK.h(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
    }

    public static ArrayList c(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (('a' <= cCharAt && cCharAt < '{') || ('0' <= cCharAt && cCharAt < ':')) {
                sb.append(cCharAt);
            } else if (sb.length() > 0) {
                AbstractC3708dj.q(sb, arrayList, 0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }

    public static BE0 d(HE0 he0) {
        boolean z;
        try {
            try {
                he0.s0();
                z = false;
                try {
                    return YF2.a.read(he0);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return DE0.O;
                    }
                    throw new CE0(e);
                }
            } catch (AU0 e2) {
                throw new CE0(e2);
            } catch (IOException e3) {
                throw new CE0(e3);
            } catch (NumberFormatException e4) {
                throw new CE0(e4);
            }
        } catch (EOFException e5) {
            e = e5;
            z = true;
        }
    }

    public static int[] e(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) A63.i(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static FZ[] f(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, FZ[] fzArr) throws IOException {
        byte[] bArr3 = AbstractC4346g63.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, AbstractC4346g63.g)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int i = (int) A63.i(fileInputStream, 2);
            byte[] bArrH = A63.h(fileInputStream, (int) A63.i(fileInputStream, 4), (int) A63.i(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
            try {
                FZ[] fzArrH = h(byteArrayInputStream, bArr2, i, fzArr);
                byteArrayInputStream.close();
                return fzArrH;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(AbstractC4346g63.a, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int i2 = (int) A63.i(fileInputStream, 1);
        byte[] bArrH2 = A63.h(fileInputStream, (int) A63.i(fileInputStream, 4), (int) A63.i(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrH2);
        try {
            FZ[] fzArrG = g(byteArrayInputStream2, i2, fzArr);
            byteArrayInputStream2.close();
            return fzArrG;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static FZ[] g(ByteArrayInputStream byteArrayInputStream, int i, FZ[] fzArr) {
        if (byteArrayInputStream.available() == 0) {
            return new FZ[0];
        }
        if (i != fzArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (int) A63.i(byteArrayInputStream, 2);
            iArr[i2] = (int) A63.i(byteArrayInputStream, 2);
            strArr[i2] = new String(A63.g(byteArrayInputStream, i3), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i; i4++) {
            FZ fz = fzArr[i4];
            if (!fz.b.equals(strArr[i4])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i5 = iArr[i4];
            fz.e = i5;
            fz.h = e(byteArrayInputStream, i5);
        }
        return fzArr;
    }

    public static FZ[] h(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, FZ[] fzArr) throws IOException {
        if (byteArrayInputStream.available() == 0) {
            return new FZ[0];
        }
        if (i != fzArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            A63.i(byteArrayInputStream, 2);
            String str = new String(A63.g(byteArrayInputStream, (int) A63.i(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jI = A63.i(byteArrayInputStream, 4);
            int i3 = (int) A63.i(byteArrayInputStream, 2);
            FZ fz = null;
            if (fzArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i4 = 0; i4 < fzArr.length; i4++) {
                    if (fzArr[i4].b.equals(strSubstring)) {
                        fz = fzArr[i4];
                        break;
                    }
                }
            }
            if (fz == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            fz.d = jI;
            int[] iArrE = e(byteArrayInputStream, i3);
            if (Arrays.equals(bArr, AbstractC4346g63.e)) {
                fz.e = i3;
                fz.h = iArrE;
            }
        }
        return fzArr;
    }

    public static FZ[] i(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, AbstractC4346g63.b)) {
            throw new IllegalStateException("Unsupported version");
        }
        int i = (int) A63.i(fileInputStream, 1);
        byte[] bArrH = A63.h(fileInputStream, (int) A63.i(fileInputStream, 4), (int) A63.i(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrH);
        try {
            FZ[] fzArrJ = j(byteArrayInputStream, str, i);
            byteArrayInputStream.close();
            return fzArrJ;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static FZ[] j(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        TreeMap treeMap;
        if (byteArrayInputStream.available() == 0) {
            return new FZ[0];
        }
        FZ[] fzArr = new FZ[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (int) A63.i(byteArrayInputStream, 2);
            int i4 = (int) A63.i(byteArrayInputStream, 2);
            fzArr[i2] = new FZ(str, new String(A63.g(byteArrayInputStream, i3), StandardCharsets.UTF_8), A63.i(byteArrayInputStream, 4), i4, (int) A63.i(byteArrayInputStream, 4), (int) A63.i(byteArrayInputStream, 4), new int[i4], new TreeMap());
        }
        for (int i5 = 0; i5 < i; i5++) {
            FZ fz = fzArr[i5];
            int iAvailable = byteArrayInputStream.available() - fz.f;
            int i6 = 0;
            while (true) {
                int iAvailable2 = byteArrayInputStream.available();
                treeMap = fz.i;
                if (iAvailable2 <= iAvailable) {
                    break;
                }
                i6 += (int) A63.i(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i6), 1);
                for (int i7 = (int) A63.i(byteArrayInputStream, 2); i7 > 0; i7--) {
                    A63.i(byteArrayInputStream, 2);
                    int i8 = (int) A63.i(byteArrayInputStream, 1);
                    if (i8 != 6 && i8 != 7) {
                        while (i8 > 0) {
                            A63.i(byteArrayInputStream, 1);
                            for (int i9 = (int) A63.i(byteArrayInputStream, 1); i9 > 0; i9--) {
                                A63.i(byteArrayInputStream, 2);
                            }
                            i8--;
                        }
                    }
                }
            }
            if (byteArrayInputStream.available() != iAvailable) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            fz.h = e(byteArrayInputStream, fz.e);
            int i10 = fz.g;
            BitSet bitSetValueOf = BitSet.valueOf(A63.g(byteArrayInputStream, (((i10 * 2) + 7) & (-8)) / 8));
            for (int i11 = 0; i11 < i10; i11++) {
                int i12 = bitSetValueOf.get(i11) ? 2 : 0;
                if (bitSetValueOf.get(i11 + i10)) {
                    i12 |= 4;
                }
                if (i12 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i11));
                    if (num == null) {
                        num = 0;
                    }
                    treeMap.put(Integer.valueOf(i11), Integer.valueOf(i12 | num.intValue()));
                }
            }
        }
        return fzArr;
    }

    public static boolean k(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, FZ[] fzArr) throws IOException {
        long j;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = AbstractC4346g63.a;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = AbstractC4346g63.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrA = a(fzArr, bArr3);
                A63.l(byteArrayOutputStream, fzArr.length, 1);
                A63.l(byteArrayOutputStream, bArrA.length, 4);
                byte[] bArrD = A63.d(bArrA);
                A63.l(byteArrayOutputStream, bArrD.length, 4);
                byteArrayOutputStream.write(bArrD);
                return true;
            }
            byte[] bArr4 = AbstractC4346g63.d;
            if (Arrays.equals(bArr, bArr4)) {
                A63.l(byteArrayOutputStream, fzArr.length, 1);
                for (FZ fz : fzArr) {
                    int size = fz.i.size() * 4;
                    String strB = b(fz.a, fz.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    A63.m(byteArrayOutputStream, strB.getBytes(charset).length);
                    A63.m(byteArrayOutputStream, fz.h.length);
                    A63.l(byteArrayOutputStream, size, 4);
                    A63.l(byteArrayOutputStream, fz.c, 4);
                    byteArrayOutputStream.write(strB.getBytes(charset));
                    Iterator it = fz.i.keySet().iterator();
                    while (it.hasNext()) {
                        A63.m(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        A63.m(byteArrayOutputStream, 0);
                    }
                    for (int i2 : fz.h) {
                        A63.m(byteArrayOutputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArr5 = AbstractC4346g63.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrA2 = a(fzArr, bArr5);
                A63.l(byteArrayOutputStream, fzArr.length, 1);
                A63.l(byteArrayOutputStream, bArrA2.length, 4);
                byte[] bArrD2 = A63.d(bArrA2);
                A63.l(byteArrayOutputStream, bArrD2.length, 4);
                byteArrayOutputStream.write(bArrD2);
                return true;
            }
            byte[] bArr6 = AbstractC4346g63.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            A63.m(byteArrayOutputStream, fzArr.length);
            for (FZ fz2 : fzArr) {
                String strB2 = b(fz2.a, fz2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                A63.m(byteArrayOutputStream, strB2.getBytes(charset2).length);
                TreeMap treeMap = fz2.i;
                A63.m(byteArrayOutputStream, treeMap.size());
                A63.m(byteArrayOutputStream, fz2.h.length);
                A63.l(byteArrayOutputStream, fz2.c, 4);
                byteArrayOutputStream.write(strB2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    A63.m(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i3 : fz2.h) {
                    A63.m(byteArrayOutputStream, i3);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            A63.m(byteArrayOutputStream2, fzArr.length);
            int i4 = 2;
            int i5 = 2;
            for (FZ fz3 : fzArr) {
                A63.l(byteArrayOutputStream2, fz3.c, 4);
                A63.l(byteArrayOutputStream2, fz3.d, 4);
                A63.l(byteArrayOutputStream2, fz3.g, 4);
                String strB3 = b(fz3.a, fz3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strB3.getBytes(charset3).length;
                A63.m(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(strB3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            QW2 qw2 = new QW2(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(qw2);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < fzArr.length) {
                try {
                    FZ fz4 = fzArr[i6];
                    A63.m(byteArrayOutputStream3, i6);
                    A63.m(byteArrayOutputStream3, fz4.e);
                    i7 = i7 + 4 + (fz4.e * 2);
                    int[] iArr = fz4.h;
                    int length3 = iArr.length;
                    int i8 = i;
                    while (i < length3) {
                        int i9 = iArr[i];
                        A63.m(byteArrayOutputStream3, i9 - i8);
                        i++;
                        i8 = i9;
                    }
                    i6++;
                    i = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            QW2 qw3 = new QW2(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(qw3);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i10 = 0;
            int i11 = 0;
            while (i10 < fzArr.length) {
                try {
                    FZ fz5 = fzArr[i10];
                    Iterator it3 = fz5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        m(byteArrayOutputStream5, fz5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            n(byteArrayOutputStream6, fz5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            A63.m(byteArrayOutputStream4, i10);
                            int length4 = byteArray3.length + i4 + byteArray4.length;
                            int i12 = i11 + 6;
                            ArrayList arrayList4 = arrayList3;
                            A63.l(byteArrayOutputStream4, length4, 4);
                            A63.m(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i11 = i12 + length4;
                            i10++;
                            arrayList3 = arrayList4;
                            i4 = 2;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i11 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i11 + ", does not match actual size " + byteArray5.length);
            }
            QW2 qw4 = new QW2(4, true, byteArray5);
            byteArrayOutputStream4.close();
            arrayList2.add(qw4);
            long j2 = 4;
            long size2 = j2 + j2 + 4 + ((long) (arrayList2.size() * 16));
            A63.l(byteArrayOutputStream, arrayList2.size(), 4);
            int i13 = 0;
            while (i13 < arrayList2.size()) {
                QW2 qw5 = (QW2) arrayList2.get(i13);
                int i14 = qw5.a;
                if (i14 == 1) {
                    j = 0;
                } else if (i14 == 2) {
                    j = 1;
                } else if (i14 == 3) {
                    j = 2;
                } else if (i14 == 4) {
                    j = 3;
                } else {
                    if (i14 != 5) {
                        throw null;
                    }
                    j = 4;
                }
                A63.l(byteArrayOutputStream, j, 4);
                A63.l(byteArrayOutputStream, size2, 4);
                boolean z = qw5.c;
                byte[] bArr7 = qw5.b;
                if (z) {
                    long length5 = bArr7.length;
                    byte[] bArrD3 = A63.d(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrD3);
                    A63.l(byteArrayOutputStream, bArrD3.length, 4);
                    A63.l(byteArrayOutputStream, length5, 4);
                    length = bArrD3.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    A63.l(byteArrayOutputStream, bArr7.length, 4);
                    A63.l(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i13++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i15));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, FZ fz, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        A63.m(byteArrayOutputStream, str.getBytes(charset).length);
        A63.m(byteArrayOutputStream, fz.e);
        A63.l(byteArrayOutputStream, fz.f, 4);
        A63.l(byteArrayOutputStream, fz.c, 4);
        A63.l(byteArrayOutputStream, fz.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, FZ fz) throws IOException {
        byte[] bArr = new byte[(((fz.g * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : fz.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i = iIntValue / 8;
                bArr[i] = (byte) (bArr[i] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i2 = iIntValue + fz.g;
                int i3 = i2 / 8;
                bArr[i3] = (byte) ((1 << (i2 % 8)) | bArr[i3]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void n(ByteArrayOutputStream byteArrayOutputStream, FZ fz) throws IOException {
        int i = 0;
        for (Map.Entry entry : fz.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                A63.m(byteArrayOutputStream, iIntValue - i);
                A63.m(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }
}
