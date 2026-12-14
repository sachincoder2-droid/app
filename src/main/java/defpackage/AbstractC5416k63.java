package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: k63, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5416k63 {
    public static final GD0 a = new GD0(9);
    public static C6986pz0 b;

    public static final int a(ArrayList arrayList, int i) {
        byte b2;
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(i3);
            if (c6447ny1.b > i) {
                b2 = 1;
            } else {
                b2 = c6447ny1.c <= i ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int b(int i, List list) {
        byte b2;
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            C6447ny1 c6447ny1 = (C6447ny1) list.get(i3);
            if (c6447ny1.d > i) {
                b2 = 1;
            } else {
                b2 = c6447ny1.e <= i ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final int c(float f, List list) {
        byte b2;
        if (f <= 0.0f) {
            return 0;
        }
        if (f >= ((C6447ny1) AbstractC6552oM.R(list)).g) {
            return AbstractC6820pM.f(list);
        }
        int size = list.size() - 1;
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) >>> 1;
            C6447ny1 c6447ny1 = (C6447ny1) list.get(i2);
            if (c6447ny1.f > f) {
                b2 = 1;
            } else {
                b2 = c6447ny1.g <= f ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i = i2 + 1;
            } else {
                if (b2 <= 0) {
                    return i2;
                }
                size = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final void d(ArrayList arrayList, long j, InterfaceC0139Bi0 interfaceC0139Bi0) {
        int size = arrayList.size();
        for (int iA = a(arrayList, SA2.e(j)); iA < size; iA++) {
            C6447ny1 c6447ny1 = (C6447ny1) arrayList.get(iA);
            if (c6447ny1.b >= SA2.d(j)) {
                return;
            }
            if (c6447ny1.b != c6447ny1.c) {
                interfaceC0139Bi0.k(c6447ny1);
            }
        }
    }

    public static String e(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }
}
