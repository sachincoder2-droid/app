package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.view.inputmethod.InputConnection;
import com.getmaya.android.MayaApplication;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: uq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8289uq0 implements InterfaceC1002Jq, EN, TJ0, OU, AF2, V43 {
    public static final C1413Np O = new C1413Np(-1.0f, -1.0f);
    public static final C1413Np P = new C1413Np(0.0f, -1.0f);
    public static final C1413Np Q = new C1413Np(1.0f, -1.0f);
    public static final C1413Np R = new C1413Np(-1.0f, 0.0f);
    public static final C1413Np S = new C1413Np(0.0f, 0.0f);
    public static final C1413Np T = new C1413Np(1.0f, 0.0f);
    public static final C1413Np U = new C1413Np(-1.0f, 1.0f);
    public static final C1413Np V = new C1413Np(0.0f, 1.0f);
    public static final C1413Np W = new C1413Np(1.0f, 1.0f);
    public static final C1309Mp X = new C1309Mp(-1.0f);
    public static final C1309Mp Y = new C1309Mp(0.0f);
    public static final C1309Mp Z = new C1309Mp(1.0f);
    public static final C1206Lp a0 = new C1206Lp(-1.0f);
    public static final C1206Lp b0 = new C1206Lp(0.0f);
    public static final C1206Lp c0 = new C1206Lp(1.0f);
    public static final C8289uq0 d0 = new C8289uq0();
    public static final C8289uq0 e0 = new C8289uq0();
    public static final C8289uq0 f0 = new C8289uq0();
    public static final C8289uq0 g0 = new C8289uq0();
    public static final /* synthetic */ C8289uq0 h0 = new C8289uq0();
    public static final /* synthetic */ C8289uq0 i0 = new C8289uq0();
    public static final C8289uq0 j0 = new C8289uq0();
    public static final KF2 k0 = new KF2();
    public static final C8289uq0 l0 = new C8289uq0();
    public static final C8289uq0 m0 = new C8289uq0();
    public static final C8289uq0 n0 = new C8289uq0();
    public static final C8289uq0 o0 = new C8289uq0();
    public static final C8289uq0 p0 = new C8289uq0();
    public static final C8289uq0 q0 = new C8289uq0();

    public static String D(C0991Jn0 c0991Jn0) {
        String strJ;
        if (((List) c0991Jn0.Q).isEmpty()) {
            String str = (String) c0991Jn0.R;
            if (AbstractC8011tn2.o(str)) {
                strJ = "empty";
            } else if (AbstractC1226Lu0.b(str)) {
                strJ = AbstractC1226Lu0.c(str) ? AbstractC6494o8.j("still_roman:", AbstractC1226Lu0.e(str).size()) : "";
            } else {
                strJ = "no_devanagari";
            }
            if (strJ.length() == 0) {
                return str;
            }
        }
        return null;
    }

    public static ArrayList E(String str) {
        List listD0 = AbstractC5868ln2.d0(str, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static ZA2 G(float f, C1794Rg0 c1794Rg0, float f2) {
        C4506gi.a.a();
        float f3 = C4506gi.e().Q;
        float f4 = f3 * f;
        return new ZA2(0L, Xa3.p(f4, 4294967296L), c1794Rg0, ((EnumC4319g11) C4506gi.c.getValue()).a(), f2 == 0.0f ? C3298cB2.c : Xa3.p(f2, 4294967296L), null, 0, Xa3.p(f4 * 1.25f, 4294967296L), null, 16645977);
    }

    public static String d(String str) {
        Object nu1;
        String str2;
        if (str == null) {
            str = "";
        }
        try {
            nu1 = Instant.parse(str);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        Instant instant = (Instant) nu1;
        if (instant == null) {
            return "";
        }
        Duration durationBetween = Duration.between(instant, Instant.now());
        long minutes = durationBetween.toMinutes();
        if (minutes < 2) {
            return "abhi";
        }
        if (minutes < 60) {
            str2 = " min pehle";
        } else if (minutes < 1440) {
            minutes = durationBetween.toHours();
            str2 = " ghante pehle";
        } else if (durationBetween.toDays() < 30) {
            minutes = durationBetween.toDays();
            str2 = " din pehle";
        } else if (durationBetween.toDays() < 365) {
            minutes = durationBetween.toDays() / ((long) 30);
            str2 = " mahine pehle";
        } else {
            minutes = durationBetween.toDays() / ((long) 365);
            str2 = " saal pehle";
        }
        return AbstractC1329Mu.f(minutes, str2);
    }

    public static long e(float f, List list) {
        float f2 = 1 - f;
        float f3 = 3 * f2;
        return C1935Sp1.i(C1935Sp1.i(C1935Sp1.i(C1935Sp1.j(f2 * f2 * f2, ((C1935Sp1) list.get(0)).a), C1935Sp1.j(f2 * f3 * f, ((C1935Sp1) list.get(1)).a)), C1935Sp1.j(f3 * f * f, ((C1935Sp1) list.get(2)).a)), C1935Sp1.j(f * f * f, ((C1935Sp1) list.get(3)).a));
    }

    public static String g(String str, int i, String str2) {
        if (str.length() <= i) {
            return str;
        }
        String strP0 = AbstractC5868ln2.p0(i, str);
        int iP = AbstractC5868ln2.P(strP0, '\n', 0, 6);
        if (iP > i / 2) {
            strP0 = AbstractC5868ln2.p0(iP, strP0);
        }
        return NK.g(strP0, "\n", str2);
    }

    public static String k() {
        C8201uW1 c8201uW1;
        XF xf = XF.a;
        C3315cG c3315cG = (C3315cG) XF.j.getValue();
        String str = (c3315cG == null || (c8201uW1 = c3315cG.f) == null) ? null : c8201uW1.b;
        return str == null ? "" : str;
    }

    public static boolean s(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        int iMin;
        if (editable == null || inputConnection == null || i < 0 || i2 < 0) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart == -1 || selectionEnd == -1 || selectionStart != selectionEnd) {
            return false;
        }
        if (z) {
            int iMax = Math.max(i, 0);
            int length = editable.length();
            if (selectionStart >= 0 && length >= selectionStart && iMax >= 0) {
                loop0: while (true) {
                    boolean z2 = false;
                    while (true) {
                        if (iMax == 0) {
                            break loop0;
                        }
                        selectionStart--;
                        if (selectionStart < 0) {
                            if (!z2) {
                                selectionStart = 0;
                                break loop0;
                            }
                            break;
                        }
                        char cCharAt = editable.charAt(selectionStart);
                        if (z2) {
                            if (Character.isHighSurrogate(cCharAt)) {
                                iMax--;
                            }
                        } else if (!Character.isSurrogate(cCharAt)) {
                            iMax--;
                        } else if (!Character.isHighSurrogate(cCharAt)) {
                            z2 = true;
                        }
                        selectionStart = -1;
                        break;
                    }
                }
            }
            selectionStart = -1;
            break;
            int iMax2 = Math.max(i2, 0);
            iMin = editable.length();
            if (selectionEnd >= 0 && iMin >= selectionEnd && iMax2 >= 0) {
                loop2: while (true) {
                    boolean z3 = false;
                    while (true) {
                        if (iMax2 != 0) {
                            if (selectionEnd >= iMin) {
                                if (!z3) {
                                    break loop2;
                                }
                                break loop2;
                            }
                            char cCharAt2 = editable.charAt(selectionEnd);
                            if (z3) {
                                if (Character.isLowSurrogate(cCharAt2)) {
                                    iMax2--;
                                    selectionEnd++;
                                }
                            } else if (!Character.isSurrogate(cCharAt2)) {
                                iMax2--;
                                selectionEnd++;
                            } else if (!Character.isLowSurrogate(cCharAt2)) {
                                selectionEnd++;
                                z3 = true;
                            }
                            iMin = -1;
                            break loop2;
                        }
                        iMin = selectionEnd;
                        break loop2;
                    }
                }
            }
            iMin = -1;
            break loop2;
            if (selectionStart == -1 || iMin == -1) {
                return false;
            }
        } else {
            selectionStart = Math.max(selectionStart - i, 0);
            iMin = Math.min(selectionEnd + i2, editable.length());
        }
        C4657hG2[] c4657hG2Arr = (C4657hG2[]) editable.getSpans(selectionStart, iMin, C4657hG2.class);
        if (c4657hG2Arr == null || c4657hG2Arr.length <= 0) {
            return false;
        }
        for (C4657hG2 c4657hG2 : c4657hG2Arr) {
            int spanStart = editable.getSpanStart(c4657hG2);
            int spanEnd = editable.getSpanEnd(c4657hG2);
            selectionStart = Math.min(spanStart, selectionStart);
            iMin = Math.max(spanEnd, iMin);
        }
        int iMax3 = Math.max(selectionStart, 0);
        int iMin2 = Math.min(iMin, editable.length());
        inputConnection.beginBatchEdit();
        editable.delete(iMax3, iMin2);
        inputConnection.endBatchEdit();
        return true;
    }

    public static String t(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        String strConcat = "/data/data/com.termux/files/home".concat("/.maya/jobs");
        sb.append("export MAYA_RUN=" + str + " PYTHONUNBUFFERED=1 MAYA_WAKE=1\n");
        sb.append("mkdir -p \"" + strConcat + "\" 2>/dev/null\n");
        sb.append("find \"" + strConcat + "\" -name '*.log' -mtime +2 -delete 2>/dev/null\n");
        sb.append("{ echo $$ > \"" + AbstractC1329Mu.j(new StringBuilder("${TMPDIR:-"), "/data/data/com.termux/files/usr", "/tmp}/maya-run-", str, ".pid") + "\"; } 2>/dev/null\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("/data/data/com.termux/files/home");
        sb.append("exec > \"" + AbstractC1329Mu.i("/.maya/jobs/", str, ".log", sb2) + "\" 2>&1 < /dev/null\n");
        sb.append("__maya_sleep() { unset MAYA_WAKE; for __p in /proc/[0-9]*; do [ \"$__p\" = \"/proc/$$\" ] && continue; grep -qsz -x \"MAYA_WAKE=1\" \"$__p/environ\" && return 0; done; command -v termux-wake-unlock > /dev/null 2>&1 && termux-wake-unlock > /dev/null 2>&1; }\ntrap __maya_sleep EXIT\ncommand -v termux-wake-lock > /dev/null 2>&1 && termux-wake-lock > /dev/null 2>&1\n");
        C5108iy2 c5108iy2 = C5108iy2.a;
        sb.append(C5108iy2.b(str2));
        sb.append("\n__maya_rc=$?\nwait\nexit $__maya_rc\n");
        return sb.toString();
    }

    public static long u(float f, long j, long j2) {
        return R73.a(((C1935Sp1.e(j2) - C1935Sp1.e(j)) * f) + C1935Sp1.e(j), ((C1935Sp1.f(j2) - C1935Sp1.f(j)) * f) + C1935Sp1.f(j));
    }

    public static EnumC4366gB y(String str) {
        String string;
        Object obj = null;
        String lowerCase = (str == null || (string = AbstractC5868ln2.s0(str).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
        if (lowerCase == null) {
            lowerCase = "";
        }
        if (lowerCase.length() == 0) {
            return null;
        }
        if (B52.i("easy", "aasaan", "asaan", "simple", "halka", "beginner", "1").contains(lowerCase)) {
            return EnumC4366gB.EASY;
        }
        if (B52.i("medium", "normal", "theek", "beech", "2").contains(lowerCase)) {
            return EnumC4366gB.MEDIUM;
        }
        if (B52.i("hard", "mushkil", "tough", "expert", "pro", "3").contains(lowerCase)) {
            return EnumC4366gB.HARD;
        }
        C5954m70 c5954m70 = EnumC4366gB.Y;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        while (c2974b0K.hasNext()) {
            Object next = c2974b0K.next();
            if (AbstractC2894ag3.b(((EnumC4366gB) next).O, lowerCase)) {
                obj = next;
                break;
            }
        }
        return (EnumC4366gB) obj;
    }

    public static String z(String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(str);
        if (strOptString == null || !(!AbstractC8011tn2.o(strOptString)) || strOptString.equals("null")) {
            return null;
        }
        return strOptString;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00a2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00db  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:43:0x0101  */
    /* JADX WARN: Code duplicated, block: B:45:0x0107  */
    /* JADX WARN: Code duplicated, block: B:46:0x010a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    /* JADX WARN: Code duplicated, block: B:51:0x0117  */
    /* JADX WARN: Code duplicated, block: B:52:0x0124  */
    /* JADX WARN: Code duplicated, block: B:57:0x0133  */
    /* JADX WARN: Code duplicated, block: B:60:0x0151  */
    /* JADX WARN: Code duplicated, block: B:68:0x0179  */
    /* JADX WARN: Code duplicated, block: B:74:0x018f  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ff  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a3 -> B:25:0x00a8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object A(java.lang.String r21, int r22, defpackage.C4883i7 r23, defpackage.InterfaceC4174fU r24) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8289uq0.A(java.lang.String, int, i7, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0084 -> B:29:0x0087). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object B(android.content.Context r10, defpackage.InterfaceC4174fU r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.TI1
            if (r0 == 0) goto L13
            r0 = r11
            TI1 r0 = (defpackage.TI1) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            TI1 r0 = new TI1
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.U
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            r3 = 1
            java.lang.String r4 = "play_room"
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r10 = r0.T
            int r2 = r0.S
            rE0 r5 = r0.R
            defpackage.Gg3.i(r11)
            goto L87
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            defpackage.Gg3.i(r11)
            rE0 r11 = com.getmaya.android.MainActivity.n0
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L4b
            java.lang.String r2 = com.getmaya.android.MainActivity.r0
            boolean r2 = defpackage.AbstractC2894ag3.b(r2, r4)
            if (r2 == 0) goto L4b
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        L4b:
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L59
            Yl2 r10 = com.getmaya.android.MainActivity.p0
            r10.getClass()
            r2 = 0
            r10.j(r2, r4)
            goto L6d
        L59:
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L6d
            java.lang.Class<com.getmaya.android.MainActivity> r5 = com.getmaya.android.MainActivity.class
            r2.<init>(r10, r5)     // Catch: java.lang.Throwable -> L6d
            r5 = 805306368(0x30000000, float:4.656613E-10)
            r2.addFlags(r5)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r5 = "open_route"
            r2.putExtra(r5, r4)     // Catch: java.lang.Throwable -> L6d
            r10.startActivity(r2)     // Catch: java.lang.Throwable -> L6d
        L6d:
            r10 = 30
            r2 = 0
            r5 = r11
            r8 = r2
            r2 = r10
            r10 = r8
        L74:
            if (r10 >= r2) goto L9b
            r0.R = r5
            r0.S = r2
            r0.T = r10
            r0.W = r3
            r6 = 100
            java.lang.Object r11 = defpackage.R03.b(r6, r0)
            if (r11 != r1) goto L87
            return r1
        L87:
            r5.getClass()
            boolean r11 = com.getmaya.android.MainActivity.o0
            if (r11 == 0) goto L99
            java.lang.String r11 = com.getmaya.android.MainActivity.r0
            boolean r11 = defpackage.AbstractC2894ag3.b(r11, r4)
            if (r11 == 0) goto L99
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        L99:
            int r10 = r10 + r3
            goto L74
        L9b:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8289uq0.B(android.content.Context, fU):java.lang.Object");
    }

    public List C(int i, int i2) {
        C1892Se2 c1892Se2 = C1892Se2.c;
        C5911ly1 c5911ly1G = AbstractC8746wY2.g(i);
        long jA = c5911ly1G == null ? R73.a((0 * 0.75f) + 0.55f, 10.45f) : R73.a(((Number) c5911ly1G.O).floatValue() + 0.5f, (9 - ((Number) c5911ly1G.P).intValue()) + 0.5f);
        C5911ly1 c5911ly1G2 = AbstractC8746wY2.g(i2);
        long jA2 = c5911ly1G2 == null ? R73.a((0 * 0.75f) + 0.55f, 10.45f) : R73.a(((Number) c5911ly1G2.O).floatValue() + 0.5f, (9 - ((Number) c5911ly1G2.P).intValue()) + 0.5f);
        long jH = C1935Sp1.h(jA2, jA);
        float fB = AbstractC9316yf3.b((float) Math.sqrt((C1935Sp1.f(jH) * C1935Sp1.f(jH)) + (C1935Sp1.e(jH) * C1935Sp1.e(jH))), 0.01f);
        long jA3 = R73.a((-C1935Sp1.f(jH)) / fB, C1935Sp1.e(jH) / fB);
        float fE = AbstractC9316yf3.e((fB * 0.08f) + 0.55f, 1.3f) * (i % 2 == 0 ? 1.0f : -1.0f);
        return AbstractC6820pM.i(new C1935Sp1(jA), new C1935Sp1(C1935Sp1.i(u(0.33f, jA, jA2), C1935Sp1.j(fE, jA3))), new C1935Sp1(C1935Sp1.h(u(0.66f, jA, jA2), C1935Sp1.j(fE, jA3))), new C1935Sp1(jA2));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object F(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        UI1 ui1;
        FW1 fw1;
        if (interfaceC4174fU instanceof UI1) {
            ui1 = (UI1) interfaceC4174fU;
            int i = ui1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                ui1.T = i - Integer.MIN_VALUE;
            } else {
                ui1 = new UI1(this, interfaceC4174fU);
            }
        } else {
            ui1 = new UI1(this, interfaceC4174fU);
        }
        Object objO = ui1.R;
        Object obj = XU.O;
        int i2 = ui1.T;
        if (i2 == 0) {
            Gg3.i(objO);
            Context context = MayaApplication.O;
            Context context2 = MayaApplication.O;
            if (context2 != null && (fw1 = (FW1) C5730lH1.Y.k(context2).i.O.getValue()) != null && fw1.c()) {
                if (fw1.h == GW1.PLAYING) {
                    JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR;
                }
            }
            XF xf = XF.a;
            C3315cG c3315cG = (C3315cG) XF.j.getValue();
            String strK = k();
            if (c3315cG == null || !c3315cG.a()) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC5040ih3.g(1, strK), false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR2.put("_reason", "nothing_to_do");
                }
                return jSONObjectR2;
            }
            if (!c3315cG.l) {
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC5040ih3.g(4, strK), false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR3.put("_reason", "nothing_to_do");
                }
                return jSONObjectR3;
            }
            ui1.T = 1;
            objO = xf.o(ui1);
            if (objO == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objO);
        }
        C5911ly1 c5911ly1 = (C5911ly1) objO;
        if (c5911ly1 != null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("SUGGESTION (engine ki sabse achhi chaal, CHALI NAHI gayi): ", AbstractC5843lh3.g((AI) c5911ly1.P), ". Board pe teer se dikha di. Boss ko batao; chalni hai ya nahi, wo khud tay karenge (khud chalein, ya 'tu chal de' bolein to play_move_for_me). Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana."), true);
        }
        JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Abhi suggestion nahi ban paya. Thodi der me dobara poochho.", false);
        if (!AbstractC8011tn2.o("error")) {
            jSONObjectR4.put("_reason", "error");
        }
        return jSONObjectR4;
    }

    @Override // defpackage.AF2
    public boolean a() {
        return false;
    }

    @Override // defpackage.TJ0
    public int b(Object obj) {
        return -1;
    }

    @Override // defpackage.AF2
    public KF2 c() {
        return k0;
    }

    @Override // defpackage.AF2
    public void f(List list, String str, InterfaceC0555Fi0 interfaceC0555Fi0) {
    }

    @Override // defpackage.TJ0
    public /* bridge */ /* synthetic */ Object getKey(int i) {
        return null;
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return AbstractC5421k73.b((Executor) c8890x5.h(new C3345cN1(DG2.class, Executor.class)));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object i(InterfaceC4174fU interfaceC4174fU, Context context, String str) throws JSONException {
        PI1 pi1;
        Context context2;
        String str2;
        C8289uq0 c8289uq0;
        String strR;
        if (interfaceC4174fU instanceof PI1) {
            pi1 = (PI1) interfaceC4174fU;
            int i = pi1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                pi1.W = i - Integer.MIN_VALUE;
            } else {
                pi1 = new PI1(this, interfaceC4174fU);
            }
        } else {
            pi1 = new PI1(this, interfaceC4174fU);
        }
        PI1 pi2 = pi1;
        Object objM = pi2.U;
        XU xu = XU.O;
        int i2 = pi2.W;
        if (i2 != 0) {
            if (i2 == 1) {
                str2 = pi2.T;
                context2 = pi2.S;
                c8289uq0 = pi2.R;
                Gg3.i(objM);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objM);
            }
            return (JSONObject) objM;
        }
        Gg3.i(objM);
        XF xf = XF.a;
        if (!XF.c()) {
            return null;
        }
        String strK = k();
        pi2.R = this;
        pi2.S = context;
        pi2.T = strK;
        pi2.W = 1;
        objM = xf.m(str, pi2);
        if (objM == xu) {
            return xu;
        }
        context2 = context;
        str2 = strK;
        c8289uq0 = this;
        HF hf = (HF) objM;
        String str3 = "needs_input";
        if (hf instanceof GF) {
            GF gf = (GF) hf;
            String strG = AbstractC5040ih3.g(gf.a, str2);
            c8289uq0.getClass();
            int iC = AbstractC0094Ax.C(gf.a);
            if (iC != 4) {
                if (iC != 5) {
                    str3 = iC != 6 ? "nothing_to_do" : "blocked_by_policy";
                } else {
                    str3 = "error";
                }
            }
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strG, false);
            if (AbstractC8011tn2.o(str3)) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", str3);
            return jSONObjectR;
        }
        if (!(hf instanceof EF)) {
            if (!(hf instanceof FF)) {
                throw new C6288nN();
            }
            DF df = ((FF) hf).a;
            pi2.R = null;
            pi2.S = null;
            pi2.T = null;
            pi2.W = 2;
            c8289uq0.getClass();
            objM = c8289uq0.v(context2, df, false, k(), pi2);
            if (objM == xu) {
                return xu;
            }
            return (JSONObject) objM;
        }
        AbstractC7731sk2 abstractC7731sk2 = ((EF) hf).a;
        if (abstractC7731sk2 instanceof C6928pk2) {
            C6928pk2 c6928pk2 = (C6928pk2) abstractC7731sk2;
            if (c6928pk2.a == 2) {
                int i3 = c6928pk2.c;
                StringBuilder sb = new StringBuilder();
                sb.append((char) ((i3 & 7) + 97));
                sb.append((char) ((i3 >> 3) + 49));
                strR = AbstractC7055qD2.k(sb.toString(), " pe Boss ka nahi, ", AbstractC5040ih3.c(str2), " ka mohra hai. Chaal NAHI chali; Boss se dobara poochho.");
            } else {
                strR = AbstractC8011tn2.r(AbstractC5843lh3.j(abstractC7731sk2), "chess_start", "nayi game (screen pe Rematch)", false);
            }
        } else {
            strR = AbstractC8011tn2.r(AbstractC5843lh3.j(abstractC7731sk2), "chess_start", "nayi game (screen pe Rematch)", false);
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", strR, false);
        if (AbstractC8011tn2.o("needs_input")) {
            return jSONObjectR2;
        }
        jSONObjectR2.put("_reason", "needs_input");
        return jSONObjectR2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object j(Context context, InterfaceC4174fU interfaceC4174fU) {
        QI1 qi1;
        C3315cG c3315cG;
        C8289uq0 c8289uq0;
        int i = 2;
        if (interfaceC4174fU instanceof QI1) {
            qi1 = (QI1) interfaceC4174fU;
            int i2 = qi1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qi1.V = i2 - Integer.MIN_VALUE;
            } else {
                qi1 = new QI1(this, interfaceC4174fU);
            }
        } else {
            qi1 = new QI1(this, interfaceC4174fU);
        }
        Object obj = qi1.T;
        XU xu = XU.O;
        int i3 = qi1.V;
        if (i3 == 0) {
            Gg3.i(obj);
            XF xf = XF.a;
            C3315cG c3315cG2 = (C3315cG) XF.j.getValue();
            if (c3315cG2 == null) {
                return null;
            }
            if (!c3315cG2.a() && c3315cG2.o == null) {
                return null;
            }
            qi1.R = this;
            qi1.S = c3315cG2;
            qi1.V = 1;
            Object objB = B(context, qi1);
            if (objB == xu) {
                return xu;
            }
            c3315cG = c3315cG2;
            obj = objB;
            c8289uq0 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3315cG = qi1.S;
            c8289uq0 = qi1.R;
            Gg3.i(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c8289uq0.getClass();
        C8201uW1 c8201uW1 = c3315cG.f;
        String str = c8201uW1 != null ? c8201uW1.b : null;
        if (str == null) {
            str = "";
        }
        String strC = AbstractC5040ih3.c(str);
        int i4 = c3315cG.d;
        StringBuilder sb = new StringBuilder(NK.h(AbstractC0094Ax.n("Dost ke saath chess: Boss ", i4 == 0 ? "safed" : "kaala", ", ", strC, " "), (i4 ^ 1) == 0 ? "safed" : "kaala", ". Chaalein: "));
        List list = c3315cG.j;
        if (list.isEmpty()) {
            sb.append("abhi koi nahi");
        } else {
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            int i5 = 0;
            for (Object obj2 : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C7933tW1 c7933tW1 = (C7933tW1) obj2;
                arrayList.add((c7933tW1.a.e == 0 ? AbstractC0094Ax.e((i5 / i) + 1, ". ") : "") + c7933tW1.a.b + (c7933tW1.d ? " (tumne Boss ke liye)" : ""));
                i5 = i6;
                i = 2;
            }
            sb.append(AbstractC6552oM.Q(AbstractC6552oM.m0(12, arrayList), " ", null, null, null, 62));
        }
        sb.append(". ");
        sb.append(AbstractC5040ih3.f(c3315cG.m, c3315cG.l, c3315cG.i, str, c3315cG.o));
        sb.append(' ');
        sb.append(AbstractC5843lh3.f(c3315cG.g));
        sb.append(' ');
        if (c3315cG.p) {
            sb.append(strC.concat(" abhi offline hain (unki seat 90 second rukti hai). "));
        }
        int iC = AbstractC0094Ax.C(c3315cG.r);
        if (iC == 1) {
            AbstractC2951au1.i("Boss ne draw offer kiya hai, ", strC, " ke jawab ka intezaar. ", sb);
        } else if (iC == 2) {
            sb.append(strC.concat(" ne draw offer kiya hai: faisla Boss ka (screen pe). "));
        }
        if (c3315cG.v) {
            sb.append("Rated game: tum Boss ki jagah nahi chal sakti. ");
        }
        sb.append("Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return AbstractC0094Ax.r("success", "message", NK.g(sb.toString(), " ", zBooleanValue ? "Board Boss ke saamne screen pe hai." : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): bina dekhe bhi bol ke khel sakte hain."), true);
    }

    public C5124j2 l(Context context) {
        C5124j2 c5124j2 = C5124j2.i;
        if (c5124j2 == null) {
            synchronized (this) {
                c5124j2 = C5124j2.i;
                if (c5124j2 == null) {
                    c5124j2 = new C5124j2(context.getApplicationContext());
                    C5124j2.i = c5124j2;
                }
            }
        }
        return c5124j2;
    }

    public C5303jh m(Context context) {
        C5303jh c5303jh = C5303jh.c;
        if (c5303jh == null) {
            synchronized (this) {
                c5303jh = C5303jh.c;
                if (c5303jh == null) {
                    c5303jh = new C5303jh(context.getApplicationContext().getSharedPreferences("maya_app_lock", 0));
                    C5303jh.c = c5303jh;
                }
            }
        }
        return c5303jh;
    }

    public C9644zu n(Context context) {
        C9644zu c9644zu = C9644zu.j;
        if (c9644zu == null) {
            synchronized (this) {
                c9644zu = C9644zu.j;
                if (c9644zu == null) {
                    c9644zu = new C9644zu(context.getApplicationContext());
                    C9644zu.j = c9644zu;
                }
            }
        }
        return c9644zu;
    }

    public C9519zR o(Context context) {
        C9519zR c9519zR = C9519zR.f;
        if (c9519zR == null) {
            synchronized (this) {
                c9519zR = C9519zR.f;
                if (c9519zR == null) {
                    c9519zR = new C9519zR(context.getApplicationContext());
                    C9519zR.f = c9519zR;
                }
            }
        }
        return c9519zR;
    }

    public FT p(Context context) {
        FT ft = FT.i;
        if (ft == null) {
            synchronized (this) {
                ft = FT.i;
                if (ft == null) {
                    ft = new FT(context.getApplicationContext());
                    FT.i = ft;
                }
            }
        }
        return ft;
    }

    @Override // defpackage.V43
    public C8626w53 q(Class cls) {
        if (!W33.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (C8626w53) W33.e(cls.asSubclass(W33.class)).m(3, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    public V70 r(Context context) {
        V70 v70 = V70.c;
        if (v70 == null) {
            synchronized (this) {
                v70 = V70.c;
                if (v70 == null) {
                    v70 = new V70(context.getApplicationContext());
                    V70.c = v70;
                }
            }
        }
        return v70;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0140  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object v(Context context, DF df, boolean z, String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        RI1 ri1;
        String strG;
        VI1 vi1;
        C8289uq0 c8289uq0;
        StringBuilder sb;
        StringBuilder sb2;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof RI1) {
            ri1 = (RI1) interfaceC4174fU;
            int i = ri1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                ri1.W = i - Integer.MIN_VALUE;
            } else {
                ri1 = new RI1(this, interfaceC4174fU);
            }
        } else {
            ri1 = new RI1(this, interfaceC4174fU);
        }
        Object objB = ri1.U;
        XU xu = XU.O;
        int i2 = ri1.W;
        if (i2 == 0) {
            Gg3.i(objB);
            AbstractC3969eh3 abstractC3969eh3 = df.a;
            if (abstractC3969eh3 != null) {
                String str2 = "needs_input";
                if (abstractC3969eh3 instanceof BF) {
                    int i3 = ((BF) abstractC3969eh3).a;
                    String strG2 = AbstractC5040ih3.g(i3, str);
                    int iC = AbstractC0094Ax.C(i3);
                    if (iC != 4) {
                        if (iC != 5) {
                            str2 = iC != 6 ? "nothing_to_do" : "blocked_by_policy";
                        } else {
                            str2 = "error";
                        }
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", strG2, false);
                    if (!AbstractC8011tn2.o(str2)) {
                        jSONObjectR.put("_reason", str2);
                    }
                } else if (abstractC3969eh3.equals(AF.b)) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Games server se connection nahi hai: chaal NAHI gayi. Internet theek hote hi dobara.", false);
                    if (!AbstractC8011tn2.o("unreachable")) {
                        jSONObjectR.put("_reason", "unreachable");
                    }
                } else if (abstractC3969eh3.equals(AF.c)) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Chaal bheji, par server ka jawab nahi aaya: gayi ya nahi, pakka nahi. 'Ho gaya' mat bolo; chess_status se dekho.", false);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR.put("_reason", "unverified");
                    }
                } else if (abstractC3969eh3.equals(AF.a)) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Engine ko is position me koi chaal nahi mili. Kuch nahi chala.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR.put("_reason", "error");
                    }
                } else {
                    if (!(abstractC3969eh3 instanceof CF)) {
                        throw new C6288nN();
                    }
                    String str3 = ((CF) abstractC3969eh3).a;
                    int iHashCode = str3.hashCode();
                    if (iHashCode != -346628827) {
                        if (iHashCode != 90385053) {
                            if (iHashCode == 247578960 && str3.equals("room_closed")) {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC5040ih3.g(3, str), false);
                                if (!AbstractC8011tn2.o("nothing_to_do")) {
                                    jSONObjectR.put("_reason", "nothing_to_do");
                                }
                            } else {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Server ne chaal nahi li (", str3, "). Kuch nahi chala."), false);
                                if (!AbstractC8011tn2.o("error")) {
                                    jSONObjectR.put("_reason", "error");
                                }
                            }
                        } else if (str3.equals("not_your_turn")) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC5040ih3.g(4, str), false);
                            if (!AbstractC8011tn2.o("nothing_to_do")) {
                                jSONObjectR.put("_reason", "nothing_to_do");
                            }
                        } else {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Server ne chaal nahi li (", str3, "). Kuch nahi chala."), false);
                            if (!AbstractC8011tn2.o("error")) {
                                jSONObjectR.put("_reason", "error");
                            }
                        }
                    } else if (str3.equals("bad_seq")) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Beech me board badal gaya (nayi chaal aa gayi): chaal NAHI gayi. chess_status dekho, phir Boss se dobara poochho.", false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                    } else {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Server ne chaal nahi li (", str3, "). Kuch nahi chala."), false);
                        if (!AbstractC8011tn2.o("error")) {
                            jSONObjectR.put("_reason", "error");
                        }
                    }
                }
                return jSONObjectR;
            }
            XF xf = XF.a;
            C3315cG c3315cG = (C3315cG) XF.j.getValue();
            StringBuilder sb3 = new StringBuilder();
            if (z) {
                sb3.append("Tumne Boss ki jagah chal di (engine ne chuni, 1400 rating ke andaaz me): ");
            } else {
                sb3.append("Boss ki chaal chal di: ");
            }
            AI ai = df.c;
            if (ai == null || (strG = AbstractC5843lh3.g(ai)) == null) {
                YF yf = df.b;
                strG = (yf == null || (vi1 = yf.f) == null) ? null : vi1.b;
                if (strG == null) {
                    strG = "";
                }
            }
            sb3.append(strG);
            sb3.append(". ");
            if (z) {
                sb3.append(AbstractC5040ih3.c(str).concat(" ki screen pe is chaal pe 'Maya ne chali' likha dikhega. "));
            }
            if (c3315cG != null) {
                sb3.append(AbstractC5040ih3.f(c3315cG.m, c3315cG.l, c3315cG.i, str, c3315cG.o));
                sb3.append(' ');
            }
            if ((c3315cG != null ? c3315cG.o : null) == null) {
                sb3.append("Tumhe koi jawabi chaal NAHI chalni: dost apni chaal khud chalega, aate hi tumhe bataya jayega. ");
            }
            sb3.append("Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. JAWAB CHHOTA: ek chhoti line. ");
            ri1.R = sb3;
            ri1.S = sb3;
            ri1.T = this;
            ri1.W = 1;
            objB = B(context, ri1);
            if (objB == xu) {
                return xu;
            }
            c8289uq0 = this;
            sb = sb3;
            sb2 = sb;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8289uq0 = ri1.T;
            sb = ri1.S;
            sb2 = ri1.R;
            Gg3.i(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        c8289uq0.getClass();
        sb.append(zBooleanValue ? "Board Boss ke saamne screen pe hai." : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): bina dekhe bhi bol ke khel sakte hain.");
        sb.append(' ');
        sb2.append("Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return AbstractC0094Ax.r("success", "message", sb2.toString(), true);
    }

    @Override // defpackage.V43
    public boolean w(Class cls) {
        return W33.class.isAssignableFrom(cls);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object x(Context context, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        SI1 si1;
        String str;
        C8289uq0 c8289uq0;
        if (interfaceC4174fU instanceof SI1) {
            si1 = (SI1) interfaceC4174fU;
            int i = si1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                si1.W = i - Integer.MIN_VALUE;
            } else {
                si1 = new SI1(this, interfaceC4174fU);
            }
        } else {
            si1 = new SI1(this, interfaceC4174fU);
        }
        SI1 si2 = si1;
        Object objV = si2.U;
        XU xu = XU.O;
        int i2 = si2.W;
        if (i2 != 0) {
            if (i2 == 1) {
                String str2 = si2.T;
                Context context2 = si2.S;
                C8289uq0 c8289uq1 = si2.R;
                Gg3.i(objV);
                str = str2;
                context = context2;
                c8289uq0 = c8289uq1;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objV);
            }
        }
        Gg3.i(objV);
        String strK = k();
        XF xf = XF.a;
        si2.R = this;
        si2.S = context;
        si2.T = strK;
        si2.W = 1;
        Object objI = xf.i(true, si2);
        if (objI == xu) {
            return xu;
        }
        str = strK;
        objV = objI;
        c8289uq0 = this;
        si2.R = null;
        si2.S = null;
        si2.T = null;
        si2.W = 2;
        objV = c8289uq0.v(context, (DF) objV, true, str, si2);
        return objV == xu ? xu : objV;
    }
}
