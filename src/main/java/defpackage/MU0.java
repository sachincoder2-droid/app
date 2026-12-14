package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class MU0 {
    /* JADX WARN: Code duplicated, block: B:44:0x0132  */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    /* JADX WARN: Code duplicated, block: B:50:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0161  */
    /* JADX WARN: Code duplicated, block: B:52:0x0168  */
    /* JADX WARN: Code duplicated, block: B:54:0x0171  */
    /* JADX WARN: Code duplicated, block: B:55:0x017d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0189  */
    /* JADX WARN: Code duplicated, block: B:58:0x018d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0195  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:73:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:74:0x0201  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a A[SYNTHETIC] */
    public static int a(int i, Object obj, Object obj2) {
        int iG;
        int iA;
        int iE;
        int i2;
        int iC;
        KV2 kv2;
        int iA2;
        int iE2;
        LU0 lu0 = (LU0) obj;
        KU0 ku0 = (KU0) obj2;
        int iE3 = 0;
        if (!lu0.isEmpty()) {
            for (Map.Entry entry : lu0.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                ku0.getClass();
                int iC2 = C5748lM.C(i);
                C6956pr2 c6956pr2 = ku0.a;
                KV2 kv3 = (KV2) c6956pr2.P;
                int i3 = C9298yc0.c;
                int iC3 = C5748lM.C(1);
                HV2 hv2 = KV2.R;
                if (kv3 == hv2) {
                    iC3 *= 2;
                }
                int iG2 = 8;
                switch (kv3.ordinal()) {
                    case 0:
                        ((Double) key).getClass();
                        iG = 8;
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i4 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i4, i4, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i5 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i5, i5, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i6 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i6, i6, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i7 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i7, i7, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i8 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i8, i8, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i9 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i9, i9, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i10 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i10, i10, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i11 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11, i11, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i12 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i12, i12, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i13 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i13, i13, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i14 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i14, i14, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i15 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i15, i15, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i16 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i16, i16, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i17 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i17, i17, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i18 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i18, i18, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i19 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i19, i19, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue >> 31) ^ (iIntValue << 1));
                                int i110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i110, i110, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue >> 63) ^ (jLongValue << 1));
                                int i111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111, i111, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 1:
                        ((Float) key).getClass();
                        iG = 4;
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i112, i112, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i113, i113, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i114, i114, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i115, i115, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i116, i116, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i117, i117, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i118, i118, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i119, i119, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i1110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1110, i1110, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i1111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111, i1111, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i1112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1112, i1112, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i1113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1113, i1113, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i1114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1114, i1114, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1115, i1115, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1116, i1116, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i1117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1117, i1117, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue2 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                                int i1118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1118, i1118, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue2 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                                int i1119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1119, i1119, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 2:
                        iG = C5748lM.G(((Long) key).longValue());
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11110, i11110, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i11111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111, i11111, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11112, i11112, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11113, i11113, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11114, i11114, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i11115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11115, i11115, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11116, i11116, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i11117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11117, i11117, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i11118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11118, i11118, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i11119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11119, i11119, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111110, i111110, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111, i111111, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111112, i111112, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111113, i111113, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111114, i111114, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111115, i111115, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue3 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                                int i111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111116, i111116, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue3 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                                int i111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111117, i111117, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 3:
                        iG = C5748lM.G(((Long) key).longValue());
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111118, i111118, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111119, i111119, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111110, i1111110, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111, i1111111, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111112, i1111112, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111113, i1111113, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111114, i1111114, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i1111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111115, i1111115, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i1111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111116, i1111116, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i1111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111117, i1111117, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i1111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111118, i1111118, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i1111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111119, i1111119, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i11111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111110, i11111110, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111, i11111111, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111112, i11111112, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i11111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111113, i11111113, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue4 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                                int i11111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111114, i11111114, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue4 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                                int i11111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111115, i11111115, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 4:
                        iG = C5748lM.u(((Integer) key).intValue());
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111116, i11111116, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i11111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111117, i11111117, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111118, i11111118, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111119, i11111119, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111110, i111111110, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111, i111111111, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111112, i111111112, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111113, i111111113, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111114, i111111114, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111115, i111111115, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111116, i111111116, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111117, i111111117, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111118, i111111118, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111119, i111111119, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111110, i1111111110, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i1111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111, i1111111111, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue5 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                                int i1111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111112, i1111111112, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue5 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                                int i1111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111113, i1111111113, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 5:
                        ((Long) key).getClass();
                        iG = 8;
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i1111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111114, i1111111114, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i1111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111115, i1111111115, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111116, i1111111116, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111117, i1111111117, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111118, i1111111118, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111119, i1111111119, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111110, i11111111110, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i11111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111, i11111111111, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i11111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111112, i11111111112, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i11111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111113, i11111111113, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i11111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111114, i11111111114, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i11111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111115, i11111111115, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i11111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111116, i11111111116, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111117, i11111111117, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111118, i11111111118, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i11111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111119, i11111111119, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue6 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                                int i111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111110, i111111111110, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue6 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                                int i111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111, i111111111111, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 6:
                        ((Integer) key).getClass();
                        iG = 4;
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111112, i111111111112, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111113, i111111111113, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111114, i111111111114, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111115, i111111111115, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111116, i111111111116, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111117, i111111111117, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111118, i111111111118, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111119, i111111111119, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i1111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111110, i1111111111110, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i1111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111, i1111111111111, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i1111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111112, i1111111111112, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i1111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111113, i1111111111113, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i1111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111114, i1111111111114, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111115, i1111111111115, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111116, i1111111111116, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i1111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111117, i1111111111117, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue7 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                                int i1111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111118, i1111111111118, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue7 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                                int i1111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111119, i1111111111119, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 7:
                        ((Boolean) key).getClass();
                        iG = 1;
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111110, i11111111111110, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i11111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111, i11111111111111, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111112, i11111111111112, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111113, i11111111111113, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111114, i11111111111114, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i11111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111115, i11111111111115, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111116, i11111111111116, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i11111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111117, i11111111111117, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i11111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111118, i11111111111118, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i11111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111119, i11111111111119, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111110, i111111111111110, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111, i111111111111111, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111112, i111111111111112, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111113, i111111111111113, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111114, i111111111111114, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111115, i111111111111115, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue8 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                                int i111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111116, i111111111111116, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue8 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                                int i111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111117, i111111111111117, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 8:
                        iG = key instanceof C1745Qu ? C5748lM.m((C1745Qu) key) : C5748lM.B((String) key);
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111118, i111111111111118, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111119, i111111111111119, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111110, i1111111111111110, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111, i1111111111111111, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111112, i1111111111111112, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111113, i1111111111111113, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111114, i1111111111111114, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i1111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111115, i1111111111111115, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i1111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111116, i1111111111111116, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i1111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111117, i1111111111111117, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i1111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111118, i1111111111111118, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i1111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111119, i1111111111111119, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i11111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111110, i11111111111111110, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111, i11111111111111111, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111112, i11111111111111112, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i11111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111113, i11111111111111113, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue9 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                                int i11111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111114, i11111111111111114, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue9 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                                int i11111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111115, i11111111111111115, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 9:
                        iG = ((AbstractC0979Jk0) ((AbstractC4580h0) key)).b(null);
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111116, i11111111111111116, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i11111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111117, i11111111111111117, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111118, i11111111111111118, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111119, i11111111111111119, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111110, i111111111111111110, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111, i111111111111111111, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111112, i111111111111111112, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111113, i111111111111111113, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111114, i111111111111111114, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111115, i111111111111111115, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111116, i111111111111111116, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111117, i111111111111111117, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111118, i111111111111111118, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111119, i111111111111111119, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111110, i1111111111111111110, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i1111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111, i1111111111111111111, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue10 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                                int i1111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111112, i1111111111111111112, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue10 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                                int i1111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111113, i1111111111111111113, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 10:
                        iA = ((AbstractC4580h0) key).a();
                        iE = C5748lM.E(iA);
                        iG = iA + iE;
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i1111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111114, i1111111111111111114, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i1111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111115, i1111111111111111115, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111116, i1111111111111111116, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111117, i1111111111111111117, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111118, i1111111111111111118, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111119, i1111111111111111119, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111110, i11111111111111111110, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i11111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111, i11111111111111111111, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i11111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111112, i11111111111111111112, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i11111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111113, i11111111111111111113, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i11111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111114, i11111111111111111114, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i11111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111115, i11111111111111111115, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i11111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111116, i11111111111111111116, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111117, i11111111111111111117, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111118, i11111111111111111118, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i11111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111119, i11111111111111111119, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue11 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                                int i111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111110, i111111111111111111110, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue11 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                                int i111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111, i111111111111111111111, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 11:
                        if (key instanceof C1745Qu) {
                            iG = C5748lM.m((C1745Qu) key);
                        } else {
                            iA = ((byte[]) key).length;
                            iE = C5748lM.E(iA);
                            iG = iA + iE;
                        }
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111112, i111111111111111111112, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111113, i111111111111111111113, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111114, i111111111111111111114, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111115, i111111111111111111115, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111116, i111111111111111111116, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111117, i111111111111111111117, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111118, i111111111111111111118, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111119, i111111111111111111119, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i1111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111110, i1111111111111111111110, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i1111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111, i1111111111111111111111, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i1111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111112, i1111111111111111111112, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i1111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111113, i1111111111111111111113, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i1111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111114, i1111111111111111111114, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111115, i1111111111111111111115, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111116, i1111111111111111111116, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i1111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111117, i1111111111111111111117, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue12 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                                int i1111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111118, i1111111111111111111118, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue12 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                                int i1111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111119, i1111111111111111111119, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 12:
                        iG = C5748lM.E(((Integer) key).intValue());
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111110, i11111111111111111111110, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i11111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111, i11111111111111111111111, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111112, i11111111111111111111112, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111113, i11111111111111111111113, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111114, i11111111111111111111114, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i11111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111115, i11111111111111111111115, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111116, i11111111111111111111116, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i11111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111117, i11111111111111111111117, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i11111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111118, i11111111111111111111118, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i11111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111119, i11111111111111111111119, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111110, i111111111111111111111110, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111, i111111111111111111111111, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111112, i111111111111111111111112, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111113, i111111111111111111111113, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111114, i111111111111111111111114, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111115, i111111111111111111111115, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue13 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                                int i111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111116, i111111111111111111111116, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue13 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                                int i111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111117, i111111111111111111111117, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case TYPE_UINT32_VALUE:
                        iG = C5748lM.u(((Integer) key).intValue());
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111118, i111111111111111111111118, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i111111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111119, i111111111111111111111119, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111110, i1111111111111111111111110, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111, i1111111111111111111111111, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111112, i1111111111111111111111112, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111113, i1111111111111111111111113, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111114, i1111111111111111111111114, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i1111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111115, i1111111111111111111111115, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i1111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111116, i1111111111111111111111116, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i1111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111117, i1111111111111111111111117, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i1111111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111118, i1111111111111111111111118, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i1111111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111119, i1111111111111111111111119, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i11111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111110, i11111111111111111111111110, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111, i11111111111111111111111111, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111112, i11111111111111111111111112, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i11111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111113, i11111111111111111111111113, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue14 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                                int i11111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111114, i11111111111111111111111114, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue14 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                                int i11111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111115, i11111111111111111111111115, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case TYPE_ENUM_VALUE:
                        ((Integer) key).getClass();
                        iG = 4;
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111116, i11111111111111111111111116, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i11111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111117, i11111111111111111111111117, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111118, i11111111111111111111111118, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111119, i11111111111111111111111119, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111110, i111111111111111111111111110, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111, i111111111111111111111111111, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111112, i111111111111111111111111112, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i111111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111113, i111111111111111111111111113, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i111111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111114, i111111111111111111111111114, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i111111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111115, i111111111111111111111111115, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i111111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111116, i111111111111111111111111116, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i111111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111117, i111111111111111111111111117, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i111111111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111118, i111111111111111111111111118, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111119, i111111111111111111111111119, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1111111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111110, i1111111111111111111111111110, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i1111111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111, i1111111111111111111111111111, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue15 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                                int i1111111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111112, i1111111111111111111111111112, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue15 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                                int i1111111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111113, i1111111111111111111111111113, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case TYPE_SFIXED32_VALUE:
                        ((Long) key).getClass();
                        iG = 8;
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i1111111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111114, i1111111111111111111111111114, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i1111111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111115, i1111111111111111111111111115, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111116, i1111111111111111111111111116, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i1111111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111117, i1111111111111111111111111117, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1111111111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111118, i1111111111111111111111111118, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i1111111111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111119, i1111111111111111111111111119, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111110, i11111111111111111111111111110, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i11111111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111, i11111111111111111111111111111, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i11111111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111112, i11111111111111111111111111112, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i11111111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111113, i11111111111111111111111111113, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i11111111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111114, i11111111111111111111111111114, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i11111111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111115, i11111111111111111111111111115, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i11111111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111116, i11111111111111111111111111116, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11111111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111117, i11111111111111111111111111117, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111118, i11111111111111111111111111118, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i11111111111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111119, i11111111111111111111111111119, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue16 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                                int i111111111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111110, i111111111111111111111111111110, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue16 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                                int i111111111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111111, i111111111111111111111111111111, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case 16:
                        int iIntValue17 = ((Integer) key).intValue();
                        iG = C5748lM.E((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i111111111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111112, i111111111111111111111111111112, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i111111111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111113, i111111111111111111111111111113, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i111111111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111114, i111111111111111111111111111114, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i111111111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111115, i111111111111111111111111111115, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111116, i111111111111111111111111111116, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i111111111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111117, i111111111111111111111111111117, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111111111111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111118, i111111111111111111111111111118, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i111111111111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111119, i111111111111111111111111111119, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i1111111111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111110, i1111111111111111111111111111110, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i1111111111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111111, i1111111111111111111111111111111, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i1111111111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111112, i1111111111111111111111111111112, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i1111111111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111113, i1111111111111111111111111111113, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i1111111111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111114, i1111111111111111111111111111114, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i1111111111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111115, i1111111111111111111111111111115, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i1111111111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111116, i1111111111111111111111111111116, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i1111111111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111117, i1111111111111111111111111111117, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue18 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                                int i1111111111111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111118, i1111111111111111111111111111118, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue17 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue17 >> 63) ^ (jLongValue17 << 1));
                                int i1111111111111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i1111111111111111111111111111119, i1111111111111111111111111111119, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    case TYPE_SINT32_VALUE:
                        long jLongValue18 = ((Long) key).longValue();
                        iG = C5748lM.G((jLongValue18 << 1) ^ (jLongValue18 >> 63));
                        i2 = iG + iC3;
                        iC = C5748lM.C(2);
                        kv2 = (KV2) c6956pr2.R;
                        if (kv2 == hv2) {
                            iC *= 2;
                        }
                        switch (kv2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i11111111111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111110, i11111111111111111111111111111110, iC2, iE3);
                                break;
                            case 1:
                                ((Float) value).getClass();
                                iG2 = 4;
                                int i11111111111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111111, i11111111111111111111111111111111, iC2, iE3);
                                break;
                            case 2:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111112, i11111111111111111111111111111112, iC2, iE3);
                                break;
                            case 3:
                                iG2 = C5748lM.G(((Long) value).longValue());
                                int i11111111111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111113, i11111111111111111111111111111113, iC2, iE3);
                                break;
                            case 4:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i11111111111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111114, i11111111111111111111111111111114, iC2, iE3);
                                break;
                            case 5:
                                ((Long) value).getClass();
                                int i11111111111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111115, i11111111111111111111111111111115, iC2, iE3);
                                break;
                            case 6:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i11111111111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111116, i11111111111111111111111111111116, iC2, iE3);
                                break;
                            case 7:
                                ((Boolean) value).getClass();
                                iG2 = 1;
                                int i11111111111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111117, i11111111111111111111111111111117, iC2, iE3);
                                break;
                            case 8:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iG2 = C5748lM.B((String) value);
                                }
                                int i11111111111111111111111111111118 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111118, i11111111111111111111111111111118, iC2, iE3);
                                break;
                            case 9:
                                iG2 = ((AbstractC0979Jk0) ((AbstractC4580h0) value)).b(null);
                                int i11111111111111111111111111111119 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i11111111111111111111111111111119, i11111111111111111111111111111119, iC2, iE3);
                                break;
                            case 10:
                                iA2 = ((AbstractC4580h0) value).a();
                                iE2 = C5748lM.E(iA2);
                                iG2 = iE2 + iA2;
                                int i111111111111111111111111111111110 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111111110, i111111111111111111111111111111110, iC2, iE3);
                                break;
                            case 11:
                                if (value instanceof C1745Qu) {
                                    iG2 = C5748lM.m((C1745Qu) value);
                                } else {
                                    iA2 = ((byte[]) value).length;
                                    iE2 = C5748lM.E(iA2);
                                    iG2 = iE2 + iA2;
                                }
                                int i111111111111111111111111111111111 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111111111, i111111111111111111111111111111111, iC2, iE3);
                                break;
                            case 12:
                                iG2 = C5748lM.E(((Integer) value).intValue());
                                int i111111111111111111111111111111112 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111111112, i111111111111111111111111111111112, iC2, iE3);
                                break;
                            case TYPE_UINT32_VALUE:
                                iG2 = C5748lM.u(((Integer) value).intValue());
                                int i111111111111111111111111111111113 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111111113, i111111111111111111111111111111113, iC2, iE3);
                                break;
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                iG2 = 4;
                                int i111111111111111111111111111111114 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111111114, i111111111111111111111111111111114, iC2, iE3);
                                break;
                            case TYPE_SFIXED32_VALUE:
                                ((Long) value).getClass();
                                int i111111111111111111111111111111115 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111111115, i111111111111111111111111111111115, iC2, iE3);
                                break;
                            case 16:
                                int iIntValue19 = ((Integer) value).intValue();
                                iG2 = C5748lM.E((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                                int i111111111111111111111111111111116 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111111116, i111111111111111111111111111111116, iC2, iE3);
                                break;
                            case TYPE_SINT32_VALUE:
                                long jLongValue19 = ((Long) value).longValue();
                                iG2 = C5748lM.G((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                                int i111111111111111111111111111111117 = iG2 + iC + i2;
                                iE3 = AbstractC7896tN0.e(i111111111111111111111111111111117, i111111111111111111111111111111117, iC2, iE3);
                                break;
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                        break;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
        return iE3;
    }

    public static LU0 b(Object obj, Object obj2) {
        LU0 lu0B = (LU0) obj;
        LU0 lu0 = (LU0) obj2;
        if (!lu0.isEmpty()) {
            if (!lu0B.O) {
                lu0B = lu0B.b();
            }
            lu0B.a();
            if (!lu0.isEmpty()) {
                lu0B.putAll(lu0);
            }
        }
        return lu0B;
    }

    public static void c(Object obj) {
        ((LU0) obj).O = false;
    }
}
