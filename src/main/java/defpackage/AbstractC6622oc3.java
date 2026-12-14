package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: oc3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6622oc3 {
    /* JADX WARN: Code duplicated, block: B:45:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code duplicated, block: B:60:0x0118  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    public static final void a(HF1 hf1, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, C7639sQ c7639sQ, int i) {
        int i2;
        String strC;
        boolean z;
        String strC2;
        InterfaceC0035Ai0 interfaceC0035Ai2;
        InterfaceC0035Ai0 interfaceC0035Ai3;
        BO1 bo1V;
        c7639sQ.d0(-1369836685);
        int i3 = (i & 14) == 0 ? i | (c7639sQ.g(hf1) ? 4 : 2) : i;
        if ((i & 112) == 0) {
            i3 |= c7639sQ.i(interfaceC0035Ai0) ? 32 : 16;
        }
        if (((i3 | 384) & 731) == 146 && c7639sQ.F()) {
            c7639sQ.V();
            interfaceC0035Ai3 = interfaceC0035Ai1;
        } else {
            c7639sQ.b0(-733708782);
            int i4 = hf1.a;
            int iC = AbstractC0094Ax.C(i4);
            InterfaceC0035Ai0 interfaceC0035Ai4 = null;
            int i5 = R.string.toolsui_play_conn_connecting;
            switch (iC) {
                case 0:
                case 4:
                    i2 = -342692353;
                    break;
                case 1:
                    strC = PU1.c(c7639sQ, -342689473, R.string.toolsui_play_conn_unlicensed, c7639sQ, false);
                    c7639sQ.r(false);
                    if (strC == null) {
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new OI1(hf1, interfaceC0035Ai0, interfaceC0035Ai4, i, 1);
                            return;
                        }
                        return;
                    }
                    z = true;
                    if (i4 != 5 && i4 != 1 && i4 != 4) {
                        z = false;
                    }
                    if (i4 != 2) {
                        strC2 = PU1.c(c7639sQ, -1730485489, R.string.toolsui_play_retry, c7639sQ, false);
                    } else {
                        c7639sQ.b0(-2105380327);
                        c7639sQ.r(false);
                        strC2 = null;
                    }
                    if (i4 != 2) {
                        interfaceC0035Ai2 = interfaceC0035Ai0;
                    } else {
                        interfaceC0035Ai2 = null;
                    }
                    AbstractC9564zb3.a(strC, z, null, strC2, interfaceC0035Ai2, c7639sQ, 0);
                    interfaceC0035Ai3 = null;
                    break;
                case 2:
                    i2 = -342686591;
                    i5 = R.string.toolsui_play_conn_switched_off;
                    break;
                case 3:
                    i2 = -342683809;
                    break;
                case 5:
                    c7639sQ.b0(-2033589389);
                    c7639sQ.r(false);
                    strC = null;
                    c7639sQ.r(false);
                    if (strC == null) {
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new OI1(hf1, interfaceC0035Ai0, interfaceC0035Ai4, i, 1);
                            return;
                        }
                        return;
                    }
                    z = true;
                    if (i4 != 5) {
                        z = false;
                    }
                    if (i4 != 2) {
                        strC2 = PU1.c(c7639sQ, -1730485489, R.string.toolsui_play_retry, c7639sQ, false);
                    } else {
                        c7639sQ.b0(-2105380327);
                        c7639sQ.r(false);
                        strC2 = null;
                    }
                    if (i4 != 2) {
                        interfaceC0035Ai2 = interfaceC0035Ai0;
                    } else {
                        interfaceC0035Ai2 = null;
                    }
                    AbstractC9564zb3.a(strC, z, null, strC2, interfaceC0035Ai2, c7639sQ, 0);
                    interfaceC0035Ai3 = null;
                    break;
                case 6:
                    i2 = -342681092;
                    i5 = R.string.toolsui_play_conn_waiting;
                    break;
                case 7:
                    i2 = -342678435;
                    i5 = R.string.toolsui_play_conn_replaced;
                    break;
                case 8:
                    c7639sQ.b0(-2033007828);
                    String str = hf1.c;
                    if (AbstractC2894ag3.b(str, "licence_required")) {
                        strC = PU1.c(c7639sQ, -342674113, R.string.toolsui_play_conn_unlicensed, c7639sQ, false);
                    } else if (AbstractC2894ag3.b(str, "suspended")) {
                        strC = PU1.c(c7639sQ, -342671650, R.string.toolsui_play_conn_suspended, c7639sQ, false);
                    } else {
                        c7639sQ.b0(-342669430);
                        strC = AbstractC5952m63.j(R.string.toolsui_play_conn_refused, new Object[]{str}, c7639sQ);
                        c7639sQ.r(false);
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(false);
                    if (strC == null) {
                        bo1V = c7639sQ.v();
                        if (bo1V != null) {
                            bo1V.d = new OI1(hf1, interfaceC0035Ai0, interfaceC0035Ai4, i, 1);
                            return;
                        }
                        return;
                    }
                    z = true;
                    if (i4 != 5) {
                        z = false;
                    }
                    if (i4 != 2) {
                        strC2 = PU1.c(c7639sQ, -1730485489, R.string.toolsui_play_retry, c7639sQ, false);
                    } else {
                        c7639sQ.b0(-2105380327);
                        c7639sQ.r(false);
                        strC2 = null;
                    }
                    if (i4 != 2) {
                        interfaceC0035Ai2 = interfaceC0035Ai0;
                    } else {
                        interfaceC0035Ai2 = null;
                    }
                    AbstractC9564zb3.a(strC, z, null, strC2, interfaceC0035Ai2, c7639sQ, 0);
                    interfaceC0035Ai3 = null;
                    break;
                default:
                    throw AbstractC3708dj.f(-342885238, c7639sQ, false);
            }
            strC = PU1.c(c7639sQ, i2, i5, c7639sQ, false);
            c7639sQ.r(false);
            if (strC == null) {
                bo1V = c7639sQ.v();
                if (bo1V != null) {
                    bo1V.d = new OI1(hf1, interfaceC0035Ai0, interfaceC0035Ai4, i, 1);
                    return;
                }
                return;
            }
            z = true;
            if (i4 != 5) {
                z = false;
            }
            if (i4 != 2) {
                strC2 = PU1.c(c7639sQ, -1730485489, R.string.toolsui_play_retry, c7639sQ, false);
            } else {
                c7639sQ.b0(-2105380327);
                c7639sQ.r(false);
                strC2 = null;
            }
            if (i4 != 2) {
                interfaceC0035Ai2 = interfaceC0035Ai0;
            } else {
                interfaceC0035Ai2 = null;
            }
            AbstractC9564zb3.a(strC, z, null, strC2, interfaceC0035Ai2, c7639sQ, 0);
            interfaceC0035Ai3 = null;
        }
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new OI1(hf1, interfaceC0035Ai0, interfaceC0035Ai3, i, 0);
        }
    }

    public static final void b(C5730lH1 c5730lH1, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(-1859869176);
        A03.a(c5730lH1, new RX0(c5730lH1, 1), c7639sQ);
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(c5730lH1, i, 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0044  */
    /* JADX WARN: Code duplicated, block: B:29:0x0047  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    public static final void c(String str, boolean z, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z2;
        BO1 bo1V;
        c7639sQ.d0(-1643314854);
        if ((i & 14) == 0) {
            i3 = (c7639sQ.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 112) == 0) {
                i3 |= c7639sQ.h(z) ? 32 : 16;
            }
            if ((i3 & 91) == 18 || !c7639sQ.F()) {
                if (i4 != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                AbstractC7956tb3.h(str, null, z2, false, AbstractC0143Bj0.O, null, c7639sQ, (i3 & 14) | 24576 | ((i3 << 3) & 896), 42);
                z = z2;
            } else {
                c7639sQ.V();
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new C5333jo(str, z, i, i2, 2);
            }
        }
        i3 |= 48;
        if ((i3 & 91) == 18) {
            if (i4 != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            AbstractC7956tb3.h(str, null, z2, false, AbstractC0143Bj0.O, null, c7639sQ, (i3 & 14) | 24576 | ((i3 << 3) & 896), 42);
            z = z2;
        } else {
            if (i4 != 0) {
                z2 = false;
            } else {
                z2 = z;
            }
            AbstractC7956tb3.h(str, null, z2, false, AbstractC0143Bj0.O, null, c7639sQ, (i3 & 14) | 24576 | ((i3 << 3) & 896), 42);
            z = z2;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5333jo(str, z, i, i2, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object d(ArrayList arrayList, InterfaceC4174fU interfaceC4174fU) {
        if (arrayList.isEmpty()) {
            return Q50.O;
        }
        VX[] vxArr = (VX[]) arrayList.toArray(new VX[0]);
        C0782Hn c0782Hn = new C0782Hn(vxArr);
        C2181Uz c2181Uz = new C2181Uz(1, AbstractC3162bg3.d(interfaceC4174fU));
        c2181Uz.w();
        int length = vxArr.length;
        C0574Fn[] c0574FnArr = new C0574Fn[length];
        for (int i = 0; i < length; i++) {
            C0019Ae0 c0019Ae0 = vxArr[i];
            c0019Ae0.d();
            C0574Fn c0574Fn = new C0574Fn(c0782Hn, c2181Uz);
            c0574Fn.T = AbstractC7981tg3.k(c0019Ae0, false, c0574Fn, 3);
            c0574FnArr[i] = c0574Fn;
        }
        C0678Gn c0678Gn = new C0678Gn(c0574FnArr);
        for (int i2 = 0; i2 < length; i2++) {
            C0574Fn c0574Fn2 = c0574FnArr[i2];
            c0574Fn2.getClass();
            C0574Fn.V.set(c0574Fn2, c0678Gn);
        }
        if (!(C2181Uz.U.get(c2181Uz) instanceof InterfaceC2655Zn1)) {
            c0678Gn.a();
        } else {
            AbstractC3697dg3.c(c2181Uz, c0678Gn);
        }
        return c2181Uz.u();
    }

    public static String e(String str) {
        return AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '\"', 8220, 8221)).toString();
    }

    public static final String f(long j, C7639sQ c7639sQ) {
        c7639sQ.b0(813733051);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-1833503291);
        boolean zF = c7639sQ.f(j);
        Object objQ = c7639sQ.Q();
        if (zF || objQ == C6300nQ.a) {
            objQ = j <= 0 ? "" : DateFormat.getTimeFormat(context).format(new Date(j));
            c7639sQ.l0(objQ);
        }
        String str = (String) objQ;
        c7639sQ.r(false);
        c7639sQ.r(false);
        return str;
    }

    public static final String g(String str, C7639sQ c7639sQ) {
        String strH;
        c7639sQ.b0(1097820075);
        if (str.equals("snakes")) {
            strH = PU1.c(c7639sQ, -553869188, R.string.toolsui_gz_chip_snakes, c7639sQ, false);
        } else {
            c7639sQ.b0(-553867300);
            strH = h(str, c7639sQ);
            c7639sQ.r(false);
        }
        c7639sQ.r(false);
        return strH;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    public static final String h(String str, C7639sQ c7639sQ) {
        int i;
        int i2;
        c7639sQ.b0(-1336071545);
        switch (str) {
            case "carrom":
                i = -1706116812;
                i2 = R.string.toolsui_carrom_title;
                str = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "snakes":
                i = -1706121164;
                i2 = R.string.toolsui_snakes_title;
                str = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "ludo":
                i = -1706118990;
                i2 = R.string.toolsui_ludo_title;
                str = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            case "chess":
                i = -1706123373;
                i2 = R.string.toolsui_games_chess;
                str = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                break;
            default:
                c7639sQ.b0(-1706114997);
                c7639sQ.r(false);
                break;
        }
        c7639sQ.r(false);
        return str;
    }

    public static C5062in i(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        C5062in c5062inB;
        if (j(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new C5062in(null, null, typedValue.data);
            }
            try {
                c5062inB = C5062in.b(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
            } catch (Exception unused) {
                c5062inB = null;
            }
            if (c5062inB != null) {
                return c5062inB;
            }
        }
        return new C5062in(null, null, 0);
    }

    public static boolean j(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    public static final String k(HD0 hd0, boolean z, String str, C7639sQ c7639sQ) {
        int i;
        int i2;
        int i3;
        int i4;
        String strC;
        int i5;
        int i6;
        c7639sQ.b0(712550804);
        switch (hd0.ordinal()) {
            case 0:
                i = -2035670184;
                i2 = R.string.toolsui_play_inv_sending;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                c7639sQ.r(false);
                return strC;
            case 1:
                c7639sQ.b0(-2035667618);
                if (z) {
                    i3 = -2035667240;
                    i4 = R.string.toolsui_play_inv_ringing;
                } else {
                    i3 = -2035665479;
                    i4 = R.string.toolsui_play_inv_incoming;
                }
                strC = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                c7639sQ.r(false);
                c7639sQ.r(false);
                return strC;
            case 2:
                i = -2035662820;
                i2 = R.string.toolsui_play_inv_not_reached;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                c7639sQ.r(false);
                return strC;
            case 3:
                i = -2035660167;
                i2 = R.string.toolsui_play_inv_accepted;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                c7639sQ.r(false);
                return strC;
            case 4:
                i = -2035657607;
                i2 = R.string.toolsui_play_inv_declined;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                c7639sQ.r(false);
                return strC;
            case 5:
                i = -2035655080;
                i2 = R.string.toolsui_play_inv_expired;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                c7639sQ.r(false);
                return strC;
            case 6:
                i = -2035652518;
                i2 = R.string.toolsui_play_inv_cancelled;
                strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                c7639sQ.r(false);
                return strC;
            case 7:
                c7639sQ.b0(1319372028);
                if (str == null) {
                    c7639sQ.b0(-2035638037);
                    if (str == null) {
                        str = "";
                    }
                    strC = AbstractC5952m63.j(R.string.toolsui_play_inv_failed, new Object[]{str}, c7639sQ);
                    c7639sQ.r(false);
                } else {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1548612125) {
                        if (iHashCode != -1379079159) {
                            if (iHashCode == -1313911455 && str.equals("timeout")) {
                                i5 = -2035646472;
                                i6 = R.string.toolsui_play_err_timeout;
                                strC = PU1.c(c7639sQ, i5, i6, c7639sQ, false);
                            } else {
                                c7639sQ.b0(-2035638037);
                                if (str == null) {
                                    str = "";
                                }
                                strC = AbstractC5952m63.j(R.string.toolsui_play_inv_failed, new Object[]{str}, c7639sQ);
                                c7639sQ.r(false);
                            }
                        } else if (str.equals("old_app")) {
                            i5 = -2035640230;
                            i6 = R.string.toolsui_plobby_inv_old_app;
                            strC = PU1.c(c7639sQ, i5, i6, c7639sQ, false);
                        } else {
                            c7639sQ.b0(-2035638037);
                            if (str == null) {
                                str = "";
                            }
                            strC = AbstractC5952m63.j(R.string.toolsui_play_inv_failed, new Object[]{str}, c7639sQ);
                            c7639sQ.r(false);
                        }
                    } else if (str.equals("offline")) {
                        i5 = -2035648744;
                        i6 = R.string.toolsui_play_err_offline;
                        strC = PU1.c(c7639sQ, i5, i6, c7639sQ, false);
                    } else {
                        c7639sQ.b0(-2035638037);
                        if (str == null) {
                            str = "";
                        }
                        strC = AbstractC5952m63.j(R.string.toolsui_play_inv_failed, new Object[]{str}, c7639sQ);
                        c7639sQ.r(false);
                    }
                }
                c7639sQ.r(false);
                c7639sQ.r(false);
                return strC;
            default:
                throw AbstractC3708dj.f(-2035820409, c7639sQ, false);
        }
    }

    public static TypedArray l(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static String m(HashMap map, Set set) {
        String string;
        Iterator it = set.iterator();
        do {
            string = null;
            if (!it.hasNext()) {
                break;
            }
            StringBuilder sb = (StringBuilder) map.get((String) it.next());
            if (sb != null) {
                string = sb.toString();
            }
        } while (string == null);
        return string == null ? "" : string;
    }

    public static final String n(C3971ei0 c3971ei0, C7639sQ c7639sQ) {
        int i;
        int i2;
        String strC;
        c7639sQ.b0(2008742008);
        int iOrdinal = c3971ei0.c.ordinal();
        if (iOrdinal == 0) {
            i = 1405385427;
            i2 = R.string.toolsui_play_online;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    c7639sQ.b0(1405390369);
                    if (c3971ei0.d > 0) {
                        c7639sQ.b0(1405391023);
                        strC = AbstractC5952m63.j(R.string.toolsui_play_last_seen, new Object[]{DateUtils.getRelativeTimeSpanString(c3971ei0.d, System.currentTimeMillis(), 60000L).toString()}, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        strC = PU1.c(c7639sQ, 1405397716, R.string.toolsui_play_offline, c7639sQ, false);
                    }
                    c7639sQ.r(false);
                } else {
                    if (iOrdinal != 3) {
                        throw AbstractC3708dj.f(1405277351, c7639sQ, false);
                    }
                    i = 1405399965;
                    i2 = R.string.toolsui_play_presence_unknown;
                }
                c7639sQ.r(false);
                return strC;
            }
            i = 1405387636;
            i2 = R.string.toolsui_play_playing;
        }
        strC = PU1.c(c7639sQ, i, i2, c7639sQ, false);
        c7639sQ.r(false);
        return strC;
    }

    public static final C5730lH1 o(C7639sQ c7639sQ) {
        c7639sQ.b0(221289800);
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        c7639sQ.b0(-1307446357);
        Object objQ = c7639sQ.Q();
        if (objQ == C6300nQ.a) {
            objQ = C5730lH1.Y.k(context);
            c7639sQ.l0(objQ);
        }
        C5730lH1 c5730lH1 = (C5730lH1) objQ;
        c7639sQ.r(false);
        c7639sQ.r(false);
        return c5730lH1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x00da  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c9  */
    public static final String p(SF1 sf1, C7639sQ c7639sQ) {
        int i;
        int i2;
        String strJ;
        int i3;
        int i4;
        int i5;
        int i6;
        c7639sQ.b0(1680796317);
        String strJ2 = null;
        if (sf1 instanceof QF1) {
            c7639sQ.b0(-703980475);
            c7639sQ.r(false);
        } else {
            if (sf1.equals(PF1.a)) {
                i5 = -438349815;
                i6 = R.string.toolsui_play_err_offline;
            } else if (sf1.equals(PF1.b)) {
                i5 = -438347159;
                i6 = R.string.toolsui_play_err_timeout;
            } else if (sf1 instanceof OF1) {
                c7639sQ.b0(-703756406);
                String str = ((OF1) sf1).a;
                switch (str) {
                    case "rate_limited":
                        i3 = -438334234;
                        i4 = R.string.toolsui_play_err_rate;
                        strJ = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                        break;
                    case "licence_required":
                        i3 = -438326007;
                        i4 = R.string.toolsui_play_err_licence;
                        strJ = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                        break;
                    case "already":
                        i3 = -438331607;
                        i4 = R.string.toolsui_play_err_already;
                        strJ = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                        break;
                    case "blocked":
                        strJ = PU1.c(c7639sQ, -438337111, R.string.toolsui_play_err_blocked, c7639sQ, false);
                        break;
                    case "limit":
                        i3 = -438328953;
                        i4 = R.string.toolsui_play_err_limit;
                        strJ = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                        break;
                    case "room_closed":
                        i3 = -438323155;
                        i4 = R.string.toolsui_play_err_room_closed;
                        strJ = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                        break;
                    case "not_found":
                        i3 = -438342869;
                        i4 = R.string.toolsui_play_err_not_found;
                        strJ = PU1.c(c7639sQ, i3, i4, c7639sQ, false);
                        break;
                    case "not_friends":
                        strJ = PU1.c(c7639sQ, -438339955, R.string.toolsui_play_err_not_friends, c7639sQ, false);
                        break;
                    default:
                        c7639sQ.b0(-438320913);
                        strJ = AbstractC5952m63.j(R.string.toolsui_play_err_other, new Object[]{str}, c7639sQ);
                        c7639sQ.r(false);
                        break;
                }
                strJ2 = strJ;
                c7639sQ.r(false);
            } else {
                if (!(sf1 instanceof RF1)) {
                    throw AbstractC3708dj.f(-438392904, c7639sQ, false);
                }
                c7639sQ.b0(-702924490);
                String str2 = ((RF1) sf1).a;
                switch (str2) {
                    case "bad_id":
                        i = -438316696;
                        i2 = R.string.toolsui_play_err_bad_id;
                        strJ2 = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                        break;
                    case "chat_empty":
                        c7639sQ.b0(-702155195);
                        c7639sQ.r(false);
                        break;
                    case "chat_not_friends":
                        strJ2 = PU1.c(c7639sQ, -438297043, R.string.toolsui_play_err_not_friends, c7639sQ, false);
                        break;
                    case "chat_blocked":
                        strJ2 = PU1.c(c7639sQ, -438294487, R.string.toolsui_play_err_blocked, c7639sQ, false);
                        break;
                    case "too_long":
                        i = -438309909;
                        i2 = R.string.toolsui_play_name_too_long;
                        strJ2 = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                        break;
                    case "too_short":
                        i = -438312308;
                        i2 = R.string.toolsui_play_name_too_short;
                        strJ2 = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                        break;
                    case "chat_bad_characters":
                        i = -438299700;
                        i2 = R.string.toolsui_play_chat_bad_chars;
                        strJ2 = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                        break;
                    case "reserved":
                        i = -438304949;
                        i2 = R.string.toolsui_play_name_reserved;
                        strJ2 = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                        break;
                    case "self":
                        i = -438314554;
                        i2 = R.string.toolsui_play_err_self;
                        strJ2 = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                        break;
                    case "chat_too_long":
                        i = -438302421;
                        i2 = R.string.toolsui_play_chat_too_long;
                        strJ2 = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                        break;
                    case "bad_characters":
                        i = -438307348;
                        i2 = R.string.toolsui_play_name_bad_chars;
                        strJ2 = PU1.c(c7639sQ, i, i2, c7639sQ, false);
                        break;
                    default:
                        c7639sQ.b0(-438291442);
                        strJ2 = AbstractC5952m63.j(R.string.toolsui_play_err_other, new Object[]{str2}, c7639sQ);
                        c7639sQ.r(false);
                        break;
                }
                c7639sQ.r(false);
            }
            strJ2 = PU1.c(c7639sQ, i5, i6, c7639sQ, false);
        }
        c7639sQ.r(false);
        return strJ2;
    }
}
