package defpackage;

import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class Nh3 {
    public static final void a(C5533kZ0 c5533kZ0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(-1431229650);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(c5533kZ0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            FW1 fw1I = i(c7639sQ);
            if (fw1I == null) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new O4(i, 6, c5533kZ0);
                    return;
                }
                return;
            }
            XI1 xi1 = ((C5998mH1) I2.f(AbstractC6622oc3.o(c7639sQ).e, c7639sQ).getValue()).a;
            String str = xi1 != null ? xi1.a : null;
            if (str == null) {
                str = "";
            }
            RO0 ro0G = g(fw1I, str);
            String strH = AbstractC6622oc3.h(fw1I.b, c7639sQ);
            if (fw1I.h == GW1.LOBBY) {
                c7639sQ.b0(1154047592);
                strH = h(fw1I, ro0G, c7639sQ);
                c7639sQ.r(false);
            } else {
                boolean z = ro0G.d;
                Boolean bool = ro0G.b;
                if (z && AbstractC2894ag3.b(bool, Boolean.TRUE)) {
                    c7639sQ.b0(1154049490);
                    strH = AbstractC5952m63.j(R.string.toolsui_plobby_bar_group_mine, new Object[]{strH}, c7639sQ);
                    c7639sQ.r(false);
                } else if (z && AbstractC2894ag3.b(bool, Boolean.FALSE)) {
                    c7639sQ.b0(1154052752);
                    String str2 = ro0G.c;
                    if (AbstractC8011tn2.o(str2)) {
                        str2 = "?";
                    }
                    strH = AbstractC5952m63.j(R.string.toolsui_plobby_bar_group_theirs, new Object[]{strH, str2}, c7639sQ);
                    c7639sQ.r(false);
                } else if (z) {
                    c7639sQ.b0(1154056200);
                    strH = h(fw1I, ro0G, c7639sQ);
                    c7639sQ.r(false);
                } else {
                    String str3 = ro0G.a;
                    if (AbstractC8011tn2.o(str3)) {
                        c7639sQ.b0(1154057818);
                        c7639sQ.r(false);
                    } else if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
                        c7639sQ.b0(1154058932);
                        strH = AbstractC5952m63.j(R.string.toolsui_gz_bar_mine, new Object[]{strH, str3}, c7639sQ);
                        c7639sQ.r(false);
                    } else if (AbstractC2894ag3.b(bool, Boolean.FALSE)) {
                        c7639sQ.b0(1154061878);
                        strH = AbstractC5952m63.j(R.string.toolsui_gz_bar_theirs, new Object[]{strH, str3}, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(1154064470);
                        strH = AbstractC5952m63.j(R.string.toolsui_gz_live_title, new Object[]{strH, str3}, c7639sQ);
                        c7639sQ.r(false);
                    }
                }
            }
            AbstractC7420rb3.e(strH, c5533kZ0, null, c7639sQ, (i2 << 3) & 112);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new O4(i, 5, c5533kZ0);
        }
    }

    public static final void b(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        String strJ;
        String strI;
        String strC;
        c7639sQ.d0(2043185593);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            FW1 fw1I = i(c7639sQ);
            if (fw1I == null) {
                BO1 bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new O4(i, 8, interfaceC0035Ai0);
                    return;
                }
                return;
            }
            XI1 xi1 = ((C5998mH1) I2.f(AbstractC6622oc3.o(c7639sQ).e, c7639sQ).getValue()).a;
            String str = null;
            String str2 = xi1 != null ? xi1.a : null;
            if (str2 == null) {
                str2 = "";
            }
            RO0 ro0G = g(fw1I, str2);
            String strH = h(fw1I, ro0G, c7639sQ);
            c7639sQ.b0(-232536926);
            c7639sQ.b0(-2116944385);
            if (fw1I.h == GW1.LOBBY) {
                strI = AbstractC5952m63.i(R.string.toolsui_plobby_live_lobby_wait, c7639sQ);
                c7639sQ.r(false);
                c7639sQ.r(false);
            } else {
                c7639sQ.r(false);
                int i3 = fw1I.f;
                Integer numValueOf = Integer.valueOf(i3);
                if (i3 <= 0) {
                    numValueOf = null;
                }
                String string = numValueOf != null ? numValueOf.toString() : null;
                String str3 = ro0G.c;
                if (AbstractC8011tn2.o(str3)) {
                    str3 = "?";
                }
                Boolean bool = Boolean.TRUE;
                Boolean bool2 = ro0G.b;
                if (AbstractC2894ag3.b(bool2, bool)) {
                    c7639sQ.b0(-2116936777);
                    if (string != null) {
                        c7639sQ.b0(-2116936367);
                        strC = AbstractC5952m63.j(R.string.toolsui_gz_live_turn_mine, new Object[]{string}, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        strC = PU1.c(c7639sQ, -2116934483, R.string.toolsui_pmatch_turn_mine, c7639sQ, false);
                    }
                    str = strC;
                    c7639sQ.r(false);
                } else if (AbstractC2894ag3.b(bool2, Boolean.FALSE)) {
                    c7639sQ.b0(-2116932251);
                    if (string != null) {
                        c7639sQ.b0(-2116931848);
                        strJ = AbstractC5952m63.j(R.string.toolsui_gz_live_turn_theirs, new Object[]{str3, string}, c7639sQ);
                    } else {
                        c7639sQ.b0(-2116929740);
                        strJ = AbstractC5952m63.j(R.string.toolsui_pmatch_turn_theirs, new Object[]{str3}, c7639sQ);
                    }
                    c7639sQ.r(false);
                    str = strJ;
                    c7639sQ.r(false);
                } else {
                    if (bool2 != null) {
                        throw AbstractC3708dj.f(-2117092932, c7639sQ, false);
                    }
                    c7639sQ.b0(-1200241695);
                    c7639sQ.r(false);
                }
                c7639sQ.r(false);
                strI = str;
            }
            AbstractC8492vb3.g(fw1I.b, strH, strI == null ? "" : strI, interfaceC0035Ai0, null, c7639sQ, (i2 << 9) & 7168);
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new O4(i, 7, interfaceC0035Ai0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x0066 A[EDGE_INSN: B:40:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final C6477o42 c(HI0 hi0, boolean z) {
        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) hi0.k0.f;
        InterfaceC4458gY interfaceC4458gY = null;
        if ((abstractC2902ai1.R & 8) != 0) {
            loop0: while (abstractC2902ai1 != null) {
                if ((abstractC2902ai1.Q & 8) == 0) {
                    if ((abstractC2902ai1.R & 8) != 0) {
                        break;
                        break;
                    }
                    abstractC2902ai1 = abstractC2902ai1.T;
                } else {
                    AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai1;
                    C8266uk1 c8266uk1 = null;
                    while (abstractC2902ai1B != null) {
                        if (abstractC2902ai1B instanceof InterfaceC5941m42) {
                            interfaceC4458gY = abstractC2902ai1B;
                            break loop0;
                        }
                        if ((abstractC2902ai1B.Q & 8) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                            int i = 0;
                            for (AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
                                if ((abstractC2902ai2.Q & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC2902ai1B = abstractC2902ai2;
                                    } else {
                                        if (c8266uk1 == null) {
                                            c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                        }
                                        if (abstractC2902ai1B != null) {
                                            c8266uk1.c(abstractC2902ai1B);
                                            abstractC2902ai1B = null;
                                        }
                                        c8266uk1.c(abstractC2902ai2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC2902ai1B = S03.b(c8266uk1);
                    }
                    if ((abstractC2902ai1.R & 8) != 0) {
                        break;
                    }
                    abstractC2902ai1 = abstractC2902ai1.T;
                }
            }
        }
        return new C6477o42(((AbstractC2902ai1) ((InterfaceC5941m42) interfaceC4458gY)).O, z, hi0, hi0.o());
    }

    public static final boolean d(String str) {
        return str.equals("games") || str.equals("play_match/{game}") || str.equals("play_chat/{peer}") || str.equals("play_friends") || str.equals("chess") || str.equals("ludo") || str.equals("snakes") || str.equals("carrom") || str.equals("play_room");
    }

    public static long e() {
        return C8427vM.b;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c A[LOOP:0: B:4:0x000d->B:37:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f A[EDGE_INSN: B:42:0x006f->B:38:0x006f BREAK  A[LOOP:0: B:4:0x000d->B:37:0x006c], SYNTHETIC] */
    public static final InterfaceC5941m42 f(HI0 hi0) {
        AbstractC2902ai1 abstractC2902ai1 = (AbstractC2902ai1) hi0.k0.f;
        Object obj = null;
        if ((abstractC2902ai1.R & 8) != 0) {
            loop0: while (abstractC2902ai1 != null) {
                if ((abstractC2902ai1.Q & 8) == 0) {
                    if ((abstractC2902ai1.R & 8) != 0) {
                        break;
                        break;
                    }
                    abstractC2902ai1 = abstractC2902ai1.T;
                } else {
                    AbstractC2902ai1 abstractC2902ai1B = abstractC2902ai1;
                    C8266uk1 c8266uk1 = null;
                    while (abstractC2902ai1B != null) {
                        if (abstractC2902ai1B instanceof InterfaceC5941m42) {
                            if (((InterfaceC5941m42) abstractC2902ai1B).q0()) {
                                obj = abstractC2902ai1B;
                                break loop0;
                            }
                        } else if ((abstractC2902ai1B.Q & 8) != 0 && (abstractC2902ai1B instanceof AbstractC5260jY)) {
                            int i = 0;
                            for (AbstractC2902ai1 abstractC2902ai2 = ((AbstractC5260jY) abstractC2902ai1B).c0; abstractC2902ai2 != null; abstractC2902ai2 = abstractC2902ai2.T) {
                                if ((abstractC2902ai2.Q & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        abstractC2902ai1B = abstractC2902ai2;
                                    } else {
                                        if (c8266uk1 == null) {
                                            c8266uk1 = new C8266uk1(new AbstractC2902ai1[16]);
                                        }
                                        if (abstractC2902ai1B != null) {
                                            c8266uk1.c(abstractC2902ai1B);
                                            abstractC2902ai1B = null;
                                        }
                                        c8266uk1.c(abstractC2902ai2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        abstractC2902ai1B = S03.b(c8266uk1);
                    }
                    if ((abstractC2902ai1.R & 8) != 0) {
                        break;
                    }
                    abstractC2902ai1 = abstractC2902ai1.T;
                }
            }
        }
        return (InterfaceC5941m42) obj;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a1  */
    public static final RO0 g(FW1 fw1, String str) {
        String str2;
        String str3;
        Object next;
        String strQ;
        Boolean boolValueOf;
        String str4;
        ArrayList arrayListH = fw1.h(str);
        String strJ = fw1.j(str);
        Iterator it = fw1.c.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            str2 = null;
            str3 = fw1.e;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            C8201uW1 c8201uW1 = (C8201uW1) next;
            if (AbstractC2894ag3.b(c8201uW1.c, str3) && !AbstractC2894ag3.b(c8201uW1.a, str)) {
                break;
            }
        }
        C8201uW1 c8201uW2 = (C8201uW1) next;
        C8201uW1 c8201uW3 = (C8201uW1) AbstractC6552oM.K(arrayListH);
        String str5 = "";
        if (arrayListH.size() > 1) {
            strQ = AbstractC6552oM.Q(arrayListH, ", ", null, null, C7872tH0.l0, 30);
        } else {
            if (c8201uW3 == null || (strQ = c8201uW3.b) == null) {
                strQ = null;
            } else if (AbstractC8011tn2.o(strQ)) {
                strQ = c8201uW3.a;
            }
            if (strQ == null) {
                strQ = "";
            }
        }
        if (strJ == null || str3.length() == 0) {
            boolValueOf = null;
        } else if (fw1.h != GW1.PLAYING) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(str3.equals(strJ));
        }
        if (c8201uW2 != null) {
            String str6 = c8201uW2.b;
            if (AbstractC8011tn2.o(str6)) {
                str6 = c8201uW2.a;
            }
            if (str6 == null) {
                if (c8201uW3 != null && (str4 = c8201uW3.b) != null) {
                    if (AbstractC8011tn2.o(str4)) {
                        str4 = c8201uW3.a;
                    }
                    str2 = str4;
                }
                if (str2 != null) {
                    str5 = str2;
                }
            } else {
                str5 = str6;
            }
        } else {
            if (c8201uW3 != null) {
                if (AbstractC8011tn2.o(str4)) {
                    str4 = c8201uW3.a;
                }
                str2 = str4;
            }
            if (str2 != null) {
                str5 = str2;
            }
        }
        return new RO0(strQ, boolValueOf, str5, arrayListH.size() > 1);
    }

    public static final String h(FW1 fw1, RO0 ro0, C7639sQ c7639sQ) {
        String strH;
        c7639sQ.b0(1228234479);
        GW1 gw1 = GW1.LOBBY;
        GW1 gw2 = fw1.h;
        List list = fw1.c;
        String str = fw1.b;
        if (gw2 == gw1) {
            c7639sQ.b0(1534687919);
            String strH2 = AbstractC6622oc3.h(str, c7639sQ);
            String strValueOf = String.valueOf(list.size());
            Integer num = fw1.v;
            strH = AbstractC5952m63.j(R.string.toolsui_plobby_live_lobby, new Object[]{strH2, strValueOf, String.valueOf(num != null ? num.intValue() : list.size())}, c7639sQ);
            c7639sQ.r(false);
        } else if (ro0.d) {
            c7639sQ.b0(1534693555);
            strH = AbstractC5952m63.j(R.string.toolsui_plobby_live_group, new Object[]{AbstractC6622oc3.h(str, c7639sQ), String.valueOf(list.size())}, c7639sQ);
            c7639sQ.r(false);
        } else {
            String str2 = ro0.a;
            if (!AbstractC8011tn2.o(str2)) {
                c7639sQ.b0(1534697821);
                strH = AbstractC5952m63.j(R.string.toolsui_gz_live_title, new Object[]{AbstractC6622oc3.h(str, c7639sQ), str2}, c7639sQ);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1534700737);
                strH = AbstractC6622oc3.h(str, c7639sQ);
                c7639sQ.r(false);
            }
        }
        c7639sQ.r(false);
        return strH;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    public static final FW1 i(C7639sQ c7639sQ) {
        c7639sQ.b0(-1200830310);
        C5730lH1 c5730lH1O = AbstractC6622oc3.o(c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1F = I2.f(c5730lH1O.i, c7639sQ);
        InterfaceC6123mk1 interfaceC6123mk1F2 = I2.f(c5730lH1O.e, c7639sQ);
        FW1 fw1 = (FW1) interfaceC6123mk1F.getValue();
        if (fw1 == null) {
            fw1 = null;
        } else {
            XI1 xi1 = ((C5998mH1) interfaceC6123mk1F2.getValue()).a;
            String str = xi1 != null ? xi1.a : null;
            if (str == null) {
                str = "";
            }
            if (!fw1.f(str)) {
                fw1 = null;
            }
        }
        c7639sQ.r(false);
        return fw1;
    }
}
