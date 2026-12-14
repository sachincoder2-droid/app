package defpackage;

import android.view.View;
import com.getmaya.android.R;
import java.net.IDN;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class Ac3 {
    public static String a(C4535gp c4535gp, String str) {
        int i = c4535gp.a;
        int i2 = c4535gp.b;
        int i3 = c4535gp.c;
        int i4 = c4535gp.d;
        int i5 = c4535gp.e;
        int i6 = c4535gp.g;
        String strG = g(c4535gp.h);
        int i7 = c4535gp.j;
        int i8 = c4535gp.i;
        int i9 = c4535gp.k;
        int i10 = c4535gp.l;
        int i11 = c4535gp.m;
        StringBuilder sbK = AbstractC1329Mu.k(i, i2, "BARGE aec3 turn frames=", " ref_frames=", " would_pause=");
        AbstractC0094Ax.x(sbK, i3, " would_commit=", i4, " would_resume=");
        AbstractC0094Ax.x(sbK, i5, " max_bands=", i6, " max_excess=");
        NK.i(i7, strG, " lines_dropped=", " calibrating=", sbK);
        AbstractC0094Ax.x(sbK, i8, " no_ref=", i9, " grace=");
        sbK.append(i10);
        sbK.append(" far=");
        sbK.append(i11);
        sbK.append(str);
        return sbK.toString();
    }

    public static String b(int i, C1721Qo c1721Qo, float f, float f2) {
        String strR = AbstractC3708dj.r(i);
        String strG = g(c1721Qo.c);
        String strM = m(f);
        String strG2 = Float.isNaN(f2) ? "-" : g(f2);
        StringBuilder sbB = AbstractC2868ab2.b("BARGE aec3 would=", strR, " bands=");
        AbstractC0094Ax.s(c1721Qo.b, " excess=", strG, " prob=", sbB);
        sbB.append(strM);
        sbB.append(" ref=");
        sbB.append(c1721Qo.d ? 1 : 0);
        sbB.append(" est_db=");
        sbB.append(strG2);
        return sbB.toString();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:50:0x008c A[LOOP:2: B:25:0x004b->B:50:0x008c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae A[LOOP:1: B:56:0x00a2->B:59:0x00ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x00b4 A[EDGE_INSN: B:82:0x00b4->B:60:0x00b4 BREAK  A[LOOP:1: B:56:0x00a2->B:59:0x00ae], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x009f A[SYNTHETIC] */
    public static final InetAddress c(int i, String str, int i2) {
        int i3;
        int i4;
        int i5;
        char cCharAt;
        int i6;
        int i7;
        int iR;
        int i8 = 16;
        byte[] bArr = new byte[16];
        int i9 = 0;
        int i10 = i;
        int i11 = -1;
        int i12 = -1;
        while (true) {
            if (i10 >= i2) {
                i3 = i8;
                break;
            }
            if (i9 == i8) {
                return null;
            }
            int i13 = i10 + 2;
            if (i13 <= i2 && str.startsWith("::", i10)) {
                if (i11 != -1) {
                    return null;
                }
                i9 += 2;
                if (i13 == i2) {
                    i3 = i8;
                    i11 = i9;
                    break;
                }
                i11 = i9;
                i12 = i13;
                i10 = i12;
                i6 = 0;
                while (i10 < i2) {
                    iR = AbstractC5471kJ2.r(str.charAt(i10));
                    if (iR != -1) {
                        break;
                        break;
                    }
                    i6 = (i6 << 4) + iR;
                    i10++;
                }
                i7 = i10 - i12;
                if (i7 != 0) {
                }
                return null;
            }
            if (i9 != 0) {
                if (!str.startsWith(":", i10)) {
                    if (str.startsWith(".", i10)) {
                        int i14 = i9 - 2;
                        int i15 = i14;
                        while (i12 < i2) {
                            if (i15 != i8) {
                                if (i15 == i14) {
                                    i4 = i12;
                                    i5 = 0;
                                    while (i4 < i2) {
                                        cCharAt = str.charAt(i4);
                                        if (AbstractC2894ag3.c(cCharAt, 48) < 0 || AbstractC2894ag3.c(cCharAt, 57) > 0) {
                                            break;
                                        }
                                        if ((i5 != 0 || i12 == i4) && (i5 = ((i5 * 10) + cCharAt) - 48) <= 255) {
                                            i4++;
                                        }
                                    }
                                    if (i4 - i12 == 0) {
                                        bArr[i15] = (byte) i5;
                                        i15++;
                                        i12 = i4;
                                        i8 = 16;
                                    }
                                } else if (str.charAt(i12) == '.') {
                                    i12++;
                                    i4 = i12;
                                    i5 = 0;
                                    while (i4 < i2) {
                                        cCharAt = str.charAt(i4);
                                        if (AbstractC2894ag3.c(cCharAt, 48) < 0) {
                                            break;
                                        }
                                        break;
                                        break;
                                    }
                                    if (i4 - i12 == 0) {
                                        bArr[i15] = (byte) i5;
                                        i15++;
                                        i12 = i4;
                                        i8 = 16;
                                    }
                                }
                            }
                        }
                        if (i15 == i9 + 2) {
                            i9 += 2;
                            i3 = 16;
                            break;
                        }
                    }
                    return null;
                }
                i10++;
            }
            i12 = i10;
            i10 = i12;
            i6 = 0;
            while (i10 < i2) {
                iR = AbstractC5471kJ2.r(str.charAt(i10));
                if (iR != -1) {
                    break;
                }
                i6 = (i6 << 4) + iR;
                i10++;
            }
            i7 = i10 - i12;
            if (i7 != 0 || i7 > 4) {
                return null;
            }
            int i16 = i9 + 1;
            bArr[i9] = (byte) ((i6 >>> 8) & 255);
            i9 += 2;
            bArr[i16] = (byte) (i6 & 255);
            i8 = 16;
        }
        if (i9 != i3) {
            if (i11 == -1) {
                return null;
            }
            int i17 = i9 - i11;
            System.arraycopy(bArr, i11, bArr, 16 - i17, i17);
            Arrays.fill(bArr, i11, (16 - i9) + i11, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static String d(String str, float f, float f2, float f3, String str2, Float f4, Float f5, String str3) {
        String strG = g(f);
        String strG2 = g(f2);
        String strG3 = g(f3);
        String strG4 = g(-22.0f);
        String strConcat = str2.length() == 0 ? "" : " by=".concat(str2);
        String strConcat2 = f4 == null ? "" : " broad_db=".concat(g(f4.floatValue()));
        String strConcat3 = f5 == null ? "" : " gate_db=".concat(g(f5.floatValue()));
        String strConcat4 = str3 != null ? " front=".concat(str3) : "";
        StringBuilder sbN = AbstractC0094Ax.n("BARGE far at=", str, " est_db=", strG, " mic_db=");
        AbstractC0707Gu0.p(sbN, strG2, " her_db=", strG3, " near_db=");
        AbstractC0707Gu0.p(sbN, strG4, strConcat, strConcat2, strConcat3);
        sbN.append(strConcat4);
        return sbN.toString();
    }

    public static String e(C5915lz1 c5915lz1, boolean z) {
        String str;
        float f = c5915lz1.b;
        String strG = Float.isNaN(f) ? "-" : g(f);
        float f2 = c5915lz1.c;
        String strG2 = Float.isNaN(f2) ? "-" : g(f2);
        String strG3 = g(c5915lz1.f);
        if (z) {
            str = " need_ms=" + c5915lz1.g;
        } else {
            str = "";
        }
        StringBuilder sbN = AbstractC0094Ax.n(" est_db=", strG, " her_db=", strG2, " run_ms=");
        sbN.append(c5915lz1.d);
        sbN.append(" loud=");
        AbstractC0707Gu0.p(sbN, c5915lz1.e, " gate_db=", strG3, str);
        sbN.append(" front=");
        sbN.append(c5915lz1.h);
        return sbN.toString();
    }

    public static final FJ1 f(View view) {
        FJ1 fj1 = (FJ1) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (fj1 != null) {
            return fj1;
        }
        FJ1 fj2 = new FJ1();
        view.setTag(R.id.pooling_container_listener_holder_tag, fj2);
        return fj2;
    }

    public static String g(float f) {
        return String.format(Locale.ROOT, "%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }

    public static String h(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return "";
        }
        List listD0 = AbstractC5868ln2.d0(string, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return " reason=".concat(AbstractC6552oM.Q(arrayList, ",", null, null, null, 62));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r4.equals("bad_json") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        if (r4.equals("plan_none") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        if (r4.equals("ultra_off") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        if (r4.equals("budget_weekly") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        if (r4.equals("bad_request") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
    
        if (r4.equals("body_too_large") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0099, code lost:
    
        if (r4.equals("plan_expired") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ac, code lost:
    
        if (r4.equals("budget_daily") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c6, code lost:
    
        if (r4.equals("ultra_daily_chars") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return new defpackage.C7095qN2(60000, 5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return new defpackage.C7095qN2(600000, 1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        return new defpackage.C7095qN2(3600000, 2, r4);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.C7095qN2 i(java.lang.String r4, int r5, boolean r6) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Ac3.i(java.lang.String, int, boolean):qN2");
    }

    public static String j(long j, long j2, String str, String str2) {
        String strH = h(str2);
        StringBuilder sbM = AbstractC0094Ax.m("BARGE resume why=", str, " pause_ms=", j);
        sbM.append(" refeed_ms=");
        sbM.append(j2);
        sbM.append(strH);
        return sbM.toString();
    }

    public static final String k(String str) {
        int i = 0;
        int i2 = -1;
        if (!AbstractC5868ln2.x(str, ":", false)) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = lowerCase.charAt(i3);
                    if (AbstractC2894ag3.c(cCharAt, 31) <= 0 || AbstractC2894ag3.c(cCharAt, 127) >= 0 || AbstractC5868ln2.K(" #%/:?@[\\]", cCharAt, 0, false, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress inetAddressC = (AbstractC8011tn2.u(str, "[", false) && AbstractC8011tn2.l(str, "]", false)) ? c(1, str, str.length() - 1) : c(0, str, str.length());
        if (inetAddressC == null) {
            return null;
        }
        byte[] address = inetAddressC.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return inetAddressC.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        int i4 = 0;
        int i5 = 0;
        while (i4 < address.length) {
            int i6 = i4;
            while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                i6 += 2;
            }
            int i7 = i6 - i4;
            if (i7 > i5 && i7 >= 4) {
                i2 = i4;
                i5 = i7;
            }
            i4 = i6 + 2;
        }
        C0702Gt c0702Gt = new C0702Gt();
        while (i < address.length) {
            if (i == i2) {
                c0702Gt.f0(58);
                i += i5;
                if (i == 16) {
                    c0702Gt.f0(58);
                }
            } else {
                if (i > 0) {
                    c0702Gt.f0(58);
                }
                byte b = address[i];
                byte[] bArr = AbstractC5471kJ2.a;
                c0702Gt.k0(((b & 255) << 8) | (address[i + 1] & 255));
                i += 2;
            }
        }
        return c0702Gt.Q();
    }

    public static String l(String str) {
        StringBuilder sb = new StringBuilder();
        String string = AbstractC5868ln2.s0(str).toString();
        int length = string.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = string.charAt(i);
            if (Qg3.j(cCharAt)) {
                z = true;
            } else {
                if (z && sb.length() > 0) {
                    sb.append(',');
                }
                if (cCharAt == '=') {
                    cCharAt = ':';
                }
                sb.append(cCharAt);
                z = false;
            }
        }
        return sb.length() == 0 ? "-" : sb.toString();
    }

    public static String m(float f) {
        return String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }
}
