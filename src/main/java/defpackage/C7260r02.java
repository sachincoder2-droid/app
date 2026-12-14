package defpackage;

import android.content.Context;
import android.util.Base64;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: r02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7260r02 {
    public final Context a;

    public C7260r02(Context context) {
        this.a = context;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:33:0x0098  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, InterfaceC4174fU interfaceC4174fU) {
        C6457o02 c6457o02;
        C7260r02 c7260r02;
        String str2;
        Object obj;
        String strP0;
        String string;
        String string2;
        String upperCase;
        if (interfaceC4174fU instanceof C6457o02) {
            c6457o02 = (C6457o02) interfaceC4174fU;
            int i = c6457o02.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6457o02.V = i - Integer.MIN_VALUE;
            } else {
                c6457o02 = new C6457o02(this, interfaceC4174fU);
            }
        } else {
            c6457o02 = new C6457o02(this, interfaceC4174fU);
        }
        Object objC = c6457o02.T;
        XU xu = XU.O;
        int i2 = c6457o02.V;
        Boolean bool = null;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c6457o02.S;
                C7260r02 c7260r03 = c6457o02.R;
                Gg3.i(objC);
                c7260r02 = c7260r03;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objC);
            }
            str2 = (String) objC;
            List list = QJ1.a;
            if (str2 != null && (string2 = AbstractC5868ln2.s0(str2).toString()) != null) {
                upperCase = string2.toUpperCase(Locale.ROOT);
                if (AbstractC8011tn2.u(upperCase, "YES", false)) {
                    bool = Boolean.TRUE;
                } else if (AbstractC8011tn2.u(upperCase, "NO", false)) {
                    bool = Boolean.FALSE;
                }
            }
            File file = AbstractC3806e6.a;
            if (bool == null) {
                obj = "unknown";
            } else {
                obj = bool;
            }
            if (str2 != null || (string = AbstractC5868ln2.s0(str2).toString()) == null) {
                strP0 = "no answer";
            } else {
                strP0 = AbstractC5868ln2.p0(60, string);
            }
            AbstractC3806e6.c("SOCIAL verify -> " + obj + " (" + strP0 + ")");
            return bool;
        }
        Gg3.i(objC);
        c6457o02.R = this;
        c6457o02.S = str;
        c6457o02.V = 1;
        objC = c(c6457o02);
        if (objC == xu) {
            return xu;
        }
        c7260r02 = this;
        String str3 = (String) objC;
        if (str3 == null) {
            return null;
        }
        String strE = AbstractC6079mb1.e("Condition: \"", str, "\". Is it clearly true on this screen right now?");
        c6457o02.R = null;
        c6457o02.S = null;
        c6457o02.V = 2;
        c7260r02.getClass();
        objC = AbstractC5030if3.h(AbstractC5651l00.b, new C6189n02(c7260r02, "You verify a condition on a phone screenshot. Answer ONLY YES or NO, then optionally one short reason. YES only if you can clearly SEE it — never guess.", strE, str3, null), c6457o02);
        if (objC == xu) {
            return xu;
        }
        str2 = (String) objC;
        List list2 = QJ1.a;
        if (str2 != null) {
            upperCase = string2.toUpperCase(Locale.ROOT);
            if (AbstractC8011tn2.u(upperCase, "YES", false)) {
                bool = Boolean.TRUE;
            } else if (AbstractC8011tn2.u(upperCase, "NO", false)) {
                bool = Boolean.FALSE;
            }
        }
        File file2 = AbstractC3806e6.a;
        if (bool == null) {
            obj = "unknown";
        } else {
            obj = bool;
        }
        if (str2 != null) {
            strP0 = "no answer";
        } else {
            strP0 = "no answer";
        }
        AbstractC3806e6.c("SOCIAL verify -> " + obj + " (" + strP0 + ")");
        return bool;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0115  */
    /* JADX WARN: Code duplicated, block: B:51:0x0127 A[LOOP:0: B:47:0x0113->B:51:0x0127, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x0133  */
    /* JADX WARN: Code duplicated, block: B:63:0x0151  */
    /* JADX WARN: Code duplicated, block: B:66:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object b(String str, List list, InterfaceC4174fU interfaceC4174fU) {
        C6725p02 c6725p02;
        String str2;
        List list2;
        Object objC;
        C7260r02 c7260r02;
        List list3;
        String str3;
        String str4;
        String string;
        int length;
        int i;
        int i2;
        int i3;
        Integer numJ;
        int iIntValue;
        Integer numValueOf;
        if (interfaceC4174fU instanceof C6725p02) {
            c6725p02 = (C6725p02) interfaceC4174fU;
            int i4 = c6725p02.W;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c6725p02.W = i4 - Integer.MIN_VALUE;
            } else {
                c6725p02 = new C6725p02(this, interfaceC4174fU);
            }
        } else {
            c6725p02 = new C6725p02(this, interfaceC4174fU);
        }
        Object objH = c6725p02.U;
        XU xu = XU.O;
        int i5 = c6725p02.W;
        Integer num = null;
        if (i5 != 0) {
            if (i5 == 1) {
                list2 = c6725p02.T;
                String str5 = c6725p02.S;
                C7260r02 c7260r03 = (C7260r02) c6725p02.R;
                Gg3.i(objH);
                c7260r02 = c7260r03;
                objC = objH;
                str2 = str5;
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list3 = (List) c6725p02.R;
                Gg3.i(objH);
            }
            str3 = (String) objH;
            List list4 = QJ1.a;
            int size = list3.size();
            if (str3 != null && (string = AbstractC5868ln2.s0(str3).toString()) != null && !AbstractC8011tn2.u(string.toUpperCase(Locale.ROOT), "NONE", false)) {
                length = string.length();
                i = 0;
                while (true) {
                    if (i < length) {
                        i2 = 1;
                        i3 = 10;
                        break;
                    }
                    if (!Character.isDigit(string.charAt(i))) {
                        string = string.substring(0, i);
                        i3 = 10;
                        i2 = 1;
                        break;
                    }
                    i++;
                }
                numJ = AbstractC7743sn2.j(i3, string);
                if (numJ != null) {
                    iIntValue = numJ.intValue() - i2;
                    numValueOf = Integer.valueOf(iIntValue);
                    if (iIntValue >= 0 && iIntValue < size) {
                        num = numValueOf;
                    }
                }
            }
            File file = AbstractC3806e6.a;
            if (num != null || (str4 = (String) list3.get(num.intValue())) == null) {
                str4 = "none";
            }
            AbstractC3806e6.c("SOCIAL pick -> " + str4 + " of " + list3.size());
            return num;
        }
        Gg3.i(objH);
        if (list.isEmpty()) {
            return null;
        }
        c6725p02.R = this;
        str2 = str;
        c6725p02.S = str2;
        list2 = list;
        c6725p02.T = list2;
        c6725p02.W = 1;
        objC = c(c6725p02);
        if (objC == xu) {
            return xu;
        }
        c7260r02 = this;
        String str6 = (String) objC;
        if (str6 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list2, 10));
        int i6 = 0;
        for (Object obj : list2) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            arrayList.add(i7 + ". " + ((String) obj));
            i6 = i7;
        }
        String strJ = AbstractC1258Mc0.j("Goal: ", str2, "\n\nOptions on screen:\n", AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62));
        c6725p02.R = list2;
        c6725p02.S = null;
        c6725p02.T = null;
        c6725p02.W = 2;
        c7260r02.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C6189n02(c7260r02, "You choose which button to press on a phone screenshot. Answer with ONLY the number of one option, or NONE. Never pick an option you are unsure of.", strJ, str6, null), c6725p02);
        if (objH == xu) {
            return xu;
        }
        list3 = list2;
        str3 = (String) objH;
        List list5 = QJ1.a;
        int size2 = list3.size();
        if (str3 != null) {
            length = string.length();
            i = 0;
            while (true) {
                if (i < length) {
                    i2 = 1;
                    i3 = 10;
                    break;
                }
                if (!Character.isDigit(string.charAt(i))) {
                    string = string.substring(0, i);
                    i3 = 10;
                    i2 = 1;
                    break;
                }
                i++;
            }
            numJ = AbstractC7743sn2.j(i3, string);
            if (numJ != null) {
                iIntValue = numJ.intValue() - i2;
                numValueOf = Integer.valueOf(iIntValue);
                if (iIntValue >= 0) {
                    num = numValueOf;
                }
            }
        }
        File file2 = AbstractC3806e6.a;
        if (num != null) {
            str4 = "none";
        } else {
            str4 = "none";
        }
        AbstractC3806e6.c("SOCIAL pick -> " + str4 + " of " + list3.size());
        return num;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(InterfaceC4174fU interfaceC4174fU) {
        C6993q02 c6993q02;
        if (interfaceC4174fU instanceof C6993q02) {
            c6993q02 = (C6993q02) interfaceC4174fU;
            int i = c6993q02.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6993q02.T = i - Integer.MIN_VALUE;
            } else {
                c6993q02 = new C6993q02(this, interfaceC4174fU);
            }
        } else {
            c6993q02 = new C6993q02(this, interfaceC4174fU);
        }
        Object objN = c6993q02.R;
        XU xu = XU.O;
        int i2 = c6993q02.T;
        if (i2 == 0) {
            Gg3.i(objN);
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            if (mayaAccessibilityService2 == null) {
                return null;
            }
            c6993q02.T = 1;
            objN = MayaAccessibilityService.N(mayaAccessibilityService2, c6993q02);
            if (objN == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objN);
        }
        byte[] bArr = (byte[]) objN;
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 2);
    }
}
