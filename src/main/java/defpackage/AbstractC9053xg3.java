package defpackage;

import java.util.ArrayList;

/* JADX INFO: renamed from: xg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9053xg3 {
    public static C6986pz0 a;
    public static C6986pz0 b;

    public static void a(long[] jArr, long[] jArr2, boolean[] zArr, ArrayList arrayList, ArrayList arrayList2) {
        int[] iArr = new int[40];
        int i = 0;
        for (int i2 = 0; i2 < 20; i2++) {
            int i3 = i2 * 2;
            iArr[i3] = (int) jArr[i2];
            iArr[i3 + 1] = (int) jArr2[i2];
            if (zArr[i2]) {
                i |= 1 << i2;
            }
        }
        arrayList.add(iArr);
        arrayList2.add(Integer.valueOf(i));
    }

    public static long b(long j, long j2) {
        return j2 >= 0 ? ((j * j2) + 16383) / 16384 : -(((j * (-j2)) + 16383) / 16384);
    }

    public static final Class c(SE0 se0) {
        Class clsA = ((InterfaceC7068qH) se0).a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsA : Double.class;
            case 104431:
                return !name.equals("int") ? clsA : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsA : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsA : Character.class;
            case 3327612:
                return !name.equals("long") ? clsA : Long.class;
            case 3625364:
                return !name.equals("void") ? clsA : Void.class;
            case 64711720:
                return !name.equals("boolean") ? clsA : Boolean.class;
            case 97526364:
                return !name.equals("float") ? clsA : Float.class;
            case 109413500:
                return !name.equals("short") ? clsA : Short.class;
            default:
                return clsA;
        }
    }

    public static void d(long[] jArr, long[] jArr2, long[] jArr3, long[] jArr4, boolean[] zArr, int i, ArrayList arrayList, ArrayList arrayList2) {
        int length = jArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (!zArr[i2]) {
                break;
                break;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= 4) {
                    break;
                }
                long j = jArr[i2];
                long[] jArr5 = AbstractC1743Qt1.a;
                long j2 = j - jArr5[i3];
                if (j2 < 91136 && (-j2) < 91136) {
                    long j3 = jArr2[i2];
                    long[] jArr6 = AbstractC1743Qt1.b;
                    long j4 = j3 - jArr6[i3];
                    if (j4 < 91136 && (-j4) < 91136) {
                        if ((j4 * j4) + (j2 * j2) < 8305770496L) {
                            zArr[i2] = false;
                            jArr3[i2] = 0;
                            jArr4[i2] = 0;
                            jArr[i2] = jArr5[i3];
                            jArr2[i2] = jArr6[i3];
                            arrayList.add(Integer.valueOf(i2));
                            arrayList2.add(Integer.valueOf(i));
                            break;
                        }
                    }
                }
                i3++;
            }
        }
    }
}
