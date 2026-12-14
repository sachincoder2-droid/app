package defpackage;

import android.view.inputmethod.ExtractedText;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class If3 {
    public static C6986pz0 b;

    public static final ExtractedText m(C6775pA2 c6775pA2) {
        ExtractedText extractedText = new ExtractedText();
        String str = c6775pA2.a.O;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j = c6775pA2.b;
        extractedText.selectionStart = SA2.e(j);
        extractedText.selectionEnd = SA2.d(j);
        extractedText.flags = !AbstractC5868ln2.y(c6775pA2.a.O, '\n') ? 1 : 0;
        return extractedText;
    }

    public static C0922Iw n(C4563gw c4563gw, long j, InterfaceC0035Ai0 interfaceC0035Ai0) {
        String str = c4563gw.e;
        if (str.length() == 0) {
            str = (String) interfaceC0035Ai0.a();
        }
        return new C0922Iw(str, AbstractC2894ag3.b(c4563gw.f, "duet") ? "duet" : "call", false, C6437nw.a(c4563gw.g, c4563gw.d, null, null, null, 0, 0, false, 126), j, j, false, 8128);
    }

    public static boolean o(Jf3 jf3, Object obj, String str) {
        Object obj2;
        C0922Iw c0922Iw = jf3 instanceof C0922Iw ? (C0922Iw) jf3 : null;
        if (c0922Iw == null) {
            return false;
        }
        C6437nw c6437nw = c0922Iw.d;
        if (obj != null && (obj2 = c6437nw.a) != null && !obj.equals(obj2)) {
            return false;
        }
        if (str.length() > 0) {
            return str.equals(c0922Iw.a);
        }
        return !c6437nw.b();
    }

    public static C1649Pw p(Jf3 jf3, Hf3 hf3, long j, InterfaceC0035Ai0 interfaceC0035Ai0) {
        C1649Pw c1649Pw;
        C1649Pw c1649Pw2;
        boolean z = true;
        boolean z2 = hf3 instanceof C5633kw;
        C1026Jw c1026Jw = C1026Jw.a;
        if (!z2) {
            if (hf3 instanceof C4027ew) {
                C4027ew c4027ew = (C4027ew) hf3;
                if (AbstractC2894ag3.b(jf3, c1026Jw) ? true : jf3 instanceof C1233Lw) {
                    return new C1649Pw(jf3, (List) null, 6);
                }
                boolean z3 = jf3 instanceof C1130Kw;
                String str = c4027ew.d;
                if (z3) {
                    C1130Kw c1130Kw = (C1130Kw) jf3;
                    c1649Pw = new C1649Pw(c1026Jw, AbstractC6820pM.i(new C2269Vv(null, c1130Kw.c, c1130Kw.a, str), new C2685Zv("call ended here while ringing reason=".concat(str)), new C1749Qv("ended", str)), 4);
                } else {
                    if (!(jf3 instanceof C0922Iw)) {
                        throw new C6288nN();
                    }
                    C0922Iw c0922Iw = (C0922Iw) jf3;
                    c1649Pw = new C1649Pw(c1026Jw, AbstractC6820pM.i(new C2269Vv(c0922Iw.d.a, "pc", c0922Iw.a, str), new C2685Zv(AbstractC1258Mc0.j("call ended here role=", c0922Iw.f(), " reason=", str)), new C1749Qv("ended", str)), 4);
                }
            } else {
                if (hf3 instanceof C4563gw) {
                    C4563gw c4563gw = (C4563gw) hf3;
                    String str2 = AbstractC2894ag3.b(c4563gw.f, "duet") ? "duet" : "call";
                    if (jf3 instanceof C1233Lw) {
                        return new C1649Pw(jf3, (List) null, 6);
                    }
                    boolean z4 = AbstractC2894ag3.b(jf3, c1026Jw) ? true : jf3 instanceof C1130Kw;
                    Object obj = c4563gw.d;
                    if (z4) {
                        C0922Iw c0922IwN = n(c4563gw, j, interfaceC0035Ai0);
                        String str3 = c0922IwN.a;
                        C2165Uv c2165Uv = new C2165Uv(obj, str3, str2);
                        String strF = c0922IwN.f();
                        int i = c4563gw.g.e;
                        StringBuilder sbN = AbstractC0094Ax.n("call invite-in mode=", str2, " -> role=", strF, " id=");
                        sbN.append(str3);
                        sbN.append(" proto=");
                        sbN.append(i);
                        c1649Pw = new C1649Pw(c0922IwN, AbstractC6820pM.i(c2165Uv, new C2685Zv(sbN.toString()), new C1749Qv(str2.equals("duet") ? "connected" : "incoming")), 4);
                    } else {
                        if (!(jf3 instanceof C0922Iw)) {
                            throw new C6288nN();
                        }
                        C0922Iw c0922Iw2 = (C0922Iw) jf3;
                        C6437nw c6437nw = c0922Iw2.d;
                        Object obj2 = c6437nw.a;
                        String str4 = c4563gw.e;
                        if (obj2 != null && obj != null && !obj.equals(obj2)) {
                            return new C1649Pw(jf3, AbstractC6820pM.i(new C2269Vv(obj, "pc", str4, "busy"), new C2685Zv("call invite-in from another device: busy")), 4);
                        }
                        boolean z5 = str4.length() == 0;
                        String str5 = c0922Iw2.a;
                        if ((!z5 || c6437nw.b()) && !str4.equals(str5)) {
                            C0922Iw c0922IwN2 = n(c4563gw, j, interfaceC0035Ai0);
                            String str6 = c0922IwN2.a;
                            C2165Uv c2165Uv2 = new C2165Uv(obj, str6, str2);
                            String strF2 = c0922IwN2.f();
                            StringBuilder sbN2 = AbstractC0094Ax.n("call superseded ", str5, " -> ", str6, " role=");
                            sbN2.append(strF2);
                            return new C1649Pw(c0922IwN2, AbstractC6820pM.i(c2165Uv2, new C2685Zv(sbN2.toString()), new C1749Qv(str2.equals("duet") ? "connected" : "incoming")), 4);
                        }
                        if (!str2.equals(c0922Iw2.b)) {
                            String str7 = str2;
                            C0922Iw c0922IwE = C0922Iw.e(c0922Iw2, str7, false, null, j, false, false, 0, 0L, null, 0L, 7129);
                            return new C1649Pw(c0922IwE, AbstractC6820pM.i(new C2165Uv(obj, str5, str7), new C2685Zv(AbstractC1258Mc0.j("call role change -> ", c0922IwE.f(), " id=", str5)), new C1749Qv("role_changed")), 4);
                        }
                        c1649Pw = new C1649Pw(C0922Iw.e(c0922Iw2, null, false, null, j, false, false, 0, 0L, null, 0L, 8159), Collections.singletonList(new C2165Uv(obj, str5, str2)), 4);
                    }
                } else if (hf3 instanceof C3225bw) {
                    C3225bw c3225bw = (C3225bw) hf3;
                    if (jf3 instanceof C1233Lw) {
                        return new C1649Pw(jf3, (List) null, 6);
                    }
                    boolean zB = AbstractC2894ag3.b(jf3, c1026Jw);
                    String str8 = c3225bw.e;
                    Object obj3 = c3225bw.d;
                    if (!zB) {
                        boolean z6 = jf3 instanceof C1130Kw;
                        C6437nw c6437nw2 = c3225bw.g;
                        if (z6) {
                            if (str8.length() != 0) {
                                C1130Kw c1130Kw2 = (C1130Kw) jf3;
                                if (!str8.equals(c1130Kw2.a)) {
                                    C2269Vv c2269Vv = new C2269Vv(obj3, "pc", str8, "superseded");
                                    StringBuilder sbB = AbstractC2868ab2.b("call stale accept id=", str8, " while ringing ");
                                    sbB.append(c1130Kw2.a);
                                    return new C1649Pw(jf3, AbstractC6820pM.i(c2269Vv, new C2685Zv(sbB.toString())), 4);
                                }
                            }
                            C1130Kw c1130Kw3 = (C1130Kw) jf3;
                            C6437nw c6437nwA = C6437nw.a(c3225bw.g, c3225bw.d, null, null, null, 0, 0, false, 126);
                            String str9 = c1130Kw3.a;
                            C0922Iw c0922Iw3 = new C0922Iw(str9, c1130Kw3.b, true, c6437nwA, j, j, false, 8128);
                            String strF3 = c0922Iw3.f();
                            String str10 = c6437nw2.b;
                            if (str10.length() == 0) {
                                str10 = "?";
                            }
                            StringBuilder sbN3 = AbstractC0094Ax.n("call accepted role=", strF3, " id=", str9, " peerVoice=");
                            sbN3.append((Object) str10);
                            sbN3.append(" proto=");
                            sbN3.append(c6437nw2.e);
                            return new C1649Pw(c0922Iw3, AbstractC6820pM.i(new C2685Zv(sbN3.toString()), new C1749Qv("connected")), 4);
                        }
                        if (!(jf3 instanceof C0922Iw)) {
                            throw new C6288nN();
                        }
                        if (!o(jf3, obj3, str8)) {
                            if (str8.length() > 0) {
                                C0922Iw c0922Iw4 = (C0922Iw) jf3;
                                if (!str8.equals(c0922Iw4.a)) {
                                    C2269Vv c2269Vv2 = new C2269Vv(obj3, "pc", str8, "superseded");
                                    StringBuilder sbB2 = AbstractC2868ab2.b("call stale accept id=", str8, " during ");
                                    sbB2.append(c0922Iw4.a);
                                    c1649Pw = new C1649Pw(jf3, AbstractC6820pM.i(c2269Vv2, new C2685Zv(sbB2.toString())), 4);
                                }
                            }
                            return new C1649Pw(jf3, (List) null, 6);
                        }
                        C0922Iw c0922Iw5 = (C0922Iw) jf3;
                        String str11 = c0922Iw5.k;
                        if (str11 == null || !AbstractC2894ag3.b(c3225bw.f, str11)) {
                            return new C1649Pw(C0922Iw.e(c0922Iw5, null, false, null, j, false, false, 0, 0L, null, 0L, 8159), (List) null, 6);
                        }
                        String str12 = c6437nw2.b;
                        int length = str12.length();
                        C6437nw c6437nw3 = c0922Iw5.d;
                        if (length == 0) {
                            str12 = c6437nw3.b;
                        }
                        String str13 = str12;
                        String str14 = c6437nw2.c;
                        if (str14.length() == 0) {
                            str14 = c6437nw3.c;
                        }
                        String str15 = str14;
                        String str16 = c6437nw2.d;
                        if (str16.length() == 0) {
                            str16 = c6437nw3.d;
                        }
                        String str17 = str16;
                        int iMax = Math.max(c6437nw3.e, c6437nw2.e);
                        int i2 = c6437nw2.f;
                        if (i2 <= 0) {
                            i2 = c6437nw3.f;
                        }
                        C0922Iw c0922IwE2 = C0922Iw.e(c0922Iw5, c0922Iw5.k, true, C6437nw.a(c6437nw3, null, str13, str15, str17, iMax, i2, c6437nw3.g || c6437nw2.g, 1), j, false, false, 0, 0L, null, 0L, 7121);
                        StringBuilder sbB3 = AbstractC2868ab2.b("call role change -> ", c0922IwE2.f(), " id=");
                        sbB3.append(c0922IwE2.a);
                        return new C1649Pw(c0922IwE2, AbstractC6820pM.i(new C2685Zv(sbB3.toString()), new C1749Qv("role_changed")), 4);
                    }
                    C2269Vv c2269Vv3 = new C2269Vv(obj3, "pc", str8, "no_answer");
                    if (str8.length() == 0) {
                        str8 = "-";
                    }
                    c1649Pw = new C1649Pw(jf3, AbstractC6820pM.i(c2269Vv3, new C2685Zv("call late accept id=" + ((Object) str8) + ": ended")), 4);
                } else {
                    if (hf3 instanceof C5901lw) {
                        C5901lw c5901lw = (C5901lw) hf3;
                        C1130Kw c1130Kw4 = jf3 instanceof C1130Kw ? (C1130Kw) jf3 : null;
                        if (c1130Kw4 == null) {
                            return new C1649Pw(jf3, (List) null, 6);
                        }
                        String str18 = c5901lw.d;
                        if (str18.length() > 0 && !AbstractC2894ag3.b(str18, c1130Kw4.a)) {
                            return new C1649Pw(jf3, (List) null, 6);
                        }
                        int i3 = c5901lw.e;
                        if (i3 <= 0) {
                            i3 = 45;
                        }
                        return new C1649Pw(C1130Kw.e(c1130Kw4, 0L, true, i3, 31), AbstractC6820pM.i(new C2685Zv(AbstractC1329Mu.g("call peer is starting Maya eta=", i3, "s")), new C1749Qv("waiting")), 4);
                    }
                    if (hf3 instanceof C3492cw) {
                        C3492cw c3492cw = (C3492cw) hf3;
                        String str19 = c3492cw.f;
                        if (str19.length() == 0) {
                            str19 = "hangup";
                        }
                        if (AbstractC2894ag3.b(jf3, c1026Jw) ? true : jf3 instanceof C1233Lw) {
                            return new C1649Pw(jf3, (List) null, 6);
                        }
                        boolean z7 = jf3 instanceof C1130Kw;
                        String str20 = c3492cw.e;
                        if (z7) {
                            if (!(str20.length() == 0) && !str20.equals(((C1130Kw) jf3).a)) {
                                return new C1649Pw(jf3, (List) null, 6);
                            }
                            c1649Pw2 = new C1649Pw(c1026Jw, AbstractC6820pM.i(new C2685Zv("call refused by peer reason=".concat(str19)), new C1749Qv("ended", str19)), 4);
                        } else {
                            if (!(jf3 instanceof C0922Iw)) {
                                throw new C6288nN();
                            }
                            if (o(jf3, c3492cw.d, str20)) {
                                return new C1649Pw(c1026Jw, AbstractC6820pM.i(new C2685Zv(AbstractC1258Mc0.j("call ended by peer role=", ((C0922Iw) jf3).f(), " reason=", str19)), new C1749Qv("ended", str19)), 4);
                            }
                            if (str20.length() == 0) {
                                str20 = "-";
                            }
                            StringBuilder sb = new StringBuilder("call end ignored id=");
                            sb.append((Object) str20);
                            sb.append(" (current ");
                            c1649Pw = new C1649Pw(jf3, Collections.singletonList(new C2685Zv(NK.h(sb, ((C0922Iw) jf3).a, ")"))), 4);
                        }
                    } else {
                        if (!(hf3 instanceof C4295fw)) {
                            if (hf3 instanceof C4831hw) {
                                C4831hw c4831hw = (C4831hw) hf3;
                                return o(jf3, c4831hw.d, c4831hw.e) ? new C1649Pw(C0922Iw.e((C0922Iw) jf3, null, false, null, j, false, false, 0, 0L, null, 0L, 8159), (List) null, 6) : new C1649Pw(jf3, (List) null, 6);
                            }
                            if (hf3.equals(C3759dw.i)) {
                                return q(jf3, j);
                            }
                            if (hf3 instanceof C5365jw ? true : hf3.equals(C3759dw.f) ? true : hf3.equals(C3759dw.g) ? true : hf3.equals(C3759dw.e) ? true : hf3.equals(C3759dw.h) ? true : hf3 instanceof C5097iw) {
                                return new C1649Pw(jf3, (List) null, 6);
                            }
                            throw new C6288nN();
                        }
                        C4295fw c4295fw = (C4295fw) hf3;
                        if (!o(jf3, c4295fw.d, c4295fw.e)) {
                            return new C1649Pw(jf3, (List) null, 6);
                        }
                        C0922Iw c0922Iw6 = (C0922Iw) jf3;
                        boolean z8 = c0922Iw6.h;
                        if (!z8 && !c4295fw.g) {
                            z = false;
                        }
                        C0922Iw c0922IwE3 = C0922Iw.e(c0922Iw6, null, false, null, j, c4295fw.f, z, 0, 0L, null, 0L, 7967);
                        ArrayList arrayList = new ArrayList();
                        if (z && !z8) {
                            arrayList.add(new C2685Zv("call peer says same room"));
                            arrayList.add(new C1749Qv("same_room"));
                        }
                        boolean z9 = c0922Iw6.g;
                        boolean z10 = c4295fw.f;
                        if (z10 != z9) {
                            arrayList.add(new C2685Zv("call peer ".concat(z10 ? "muted" : "unmuted")));
                        }
                        c1649Pw = new C1649Pw(c0922IwE3, arrayList, 4);
                    }
                }
            }
            return c1649Pw;
        }
        C5633kw c5633kw = (C5633kw) hf3;
        boolean z11 = jf3 instanceof C1233Lw;
        EnumC1400Nl2 enumC1400Nl2 = EnumC1400Nl2.R;
        if (z11) {
            return new C1649Pw(jf3, Collections.singletonList(new C2685Zv("call start refused: a ring is up")), enumC1400Nl2);
        }
        if (AbstractC2894ag3.b(jf3, c1026Jw)) {
            String str21 = (String) interfaceC0035Ai0.a();
            String str22 = c5633kw.d;
            String str23 = c5633kw.e;
            C1130Kw c1130Kw5 = new C1130Kw(str21, str22, str23, j, j, false, 0);
            C2477Xv c2477Xv = new C2477Xv(null, str23, str21, str22);
            StringBuilder sbN4 = AbstractC0094Ax.n("call start to=", str23, " mode=", str22, " id=");
            sbN4.append(str21);
            return new C1649Pw(c1130Kw5, AbstractC6820pM.i(c2477Xv, new C2685Zv(sbN4.toString())), EnumC1400Nl2.O);
        }
        boolean z12 = jf3 instanceof C1130Kw;
        EnumC1400Nl2 enumC1400Nl3 = EnumC1400Nl2.P;
        String str24 = c5633kw.d;
        if (z12) {
            StringBuilder sb2 = new StringBuilder("call start refused: already ringing (");
            String str25 = ((C1130Kw) jf3).b;
            List listSingletonList = Collections.singletonList(new C2685Zv(NK.h(sb2, str25, ")")));
            if (AbstractC2894ag3.b(str25, str24)) {
                enumC1400Nl2 = enumC1400Nl3;
            }
            return new C1649Pw(jf3, listSingletonList, enumC1400Nl2);
        }
        if (!(jf3 instanceof C0922Iw)) {
            throw new C6288nN();
        }
        C0922Iw c0922Iw7 = (C0922Iw) jf3;
        String str26 = c0922Iw7.b;
        if (AbstractC2894ag3.b(str26, str24) || AbstractC2894ag3.b(c0922Iw7.k, str24)) {
            return new C1649Pw(jf3, Collections.singletonList(new C2685Zv(AbstractC6079mb1.e("call start refused: ", str26, " already up"))), enumC1400Nl3);
        }
        if (!AbstractC2894ag3.b(str26, "call") || !AbstractC2894ag3.b(str24, "duet")) {
            return new C1649Pw(jf3, Collections.singletonList(new C2685Zv(AbstractC1258Mc0.j("call start refused: ", str26, " up, asked ", str24))), enumC1400Nl2);
        }
        C0922Iw c0922IwE4 = C0922Iw.e(c0922Iw7, null, false, null, 0L, false, false, 0, 0L, "duet", 0L, 7167);
        Object obj4 = c0922Iw7.d.a;
        String str27 = c5633kw.e;
        String str28 = c0922Iw7.a;
        c1649Pw2 = new C1649Pw(c0922IwE4, AbstractC6820pM.i(new C2477Xv(obj4, str27, str28, "duet"), new C2685Zv("call upgrade to duet id=".concat(str28))), EnumC1400Nl2.Q);
        return c1649Pw2;
    }

    public static C1649Pw q(Jf3 jf3, long j) {
        C1649Pw c1649Pw;
        C1026Jw c1026Jw = C1026Jw.a;
        if (jf3.equals(c1026Jw) ? true : jf3 instanceof C1233Lw) {
            return new C1649Pw(jf3, (List) null, 6);
        }
        if (jf3 instanceof C1130Kw) {
            C1130Kw c1130Kw = (C1130Kw) jf3;
            boolean z = c1130Kw.f;
            long jI = z ? 25000 + (((long) AbstractC9316yf3.i(c1130Kw.g, 10, 180)) * 1000) : 25000L;
            long j2 = j - c1130Kw.d;
            String str = c1130Kw.a;
            String str2 = c1130Kw.c;
            if (j2 <= jI) {
                return j - c1130Kw.e >= 5000 ? new C1649Pw(C1130Kw.e(c1130Kw, j, false, 0, 111), Collections.singletonList(new C2477Xv(null, str2, str, c1130Kw.b)), 4) : new C1649Pw(jf3, (List) null, 6);
            }
            c1649Pw = new C1649Pw(c1026Jw, AbstractC6820pM.i(new C2269Vv(null, str2, str, "no_answer"), new C2685Zv("call never answered after " + jI + "ms (waiting=" + z + ")"), new C1749Qv("ended", "no_answer")), 4);
        } else {
            if (!(jf3 instanceof C0922Iw)) {
                throw new C6288nN();
            }
            C0922Iw c0922Iw = (C0922Iw) jf3;
            C6437nw c6437nw = c0922Iw.d;
            long jMax = Math.max(20000L, ((long) AbstractC9316yf3.i(c6437nw.f, 0, 30)) * 4000);
            if (!c6437nw.b()) {
                return new C1649Pw(jf3, (List) null, 6);
            }
            long j3 = j - c0922Iw.f;
            Object obj = c6437nw.a;
            String str3 = c0922Iw.a;
            if (j3 <= jMax) {
                if (j - c0922Iw.j < 5000) {
                    return new C1649Pw(jf3, (List) null, 6);
                }
                int i = c0922Iw.i + 1;
                return new C1649Pw(C0922Iw.e(c0922Iw, null, false, null, 0L, false, false, i, j, null, 0L, 7423), Collections.singletonList(new C2373Wv(str3, i, obj)), 4);
            }
            c1649Pw = new C1649Pw(c1026Jw, AbstractC6820pM.i(new C2269Vv(obj, "pc", str3, "peer_silent"), new C2685Zv(AbstractC2951au1.f(j3, "call peer silent ", "ms: ended")), new C1749Qv("ended", "peer_silent")), 4);
        }
        return c1649Pw;
    }
}
