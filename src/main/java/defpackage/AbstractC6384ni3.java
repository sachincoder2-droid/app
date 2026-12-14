package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: ni3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6384ni3 {
    public static volatile Boolean a;
    public static C6986pz0 b;

    /* JADX WARN: Code duplicated, block: B:102:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x01f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x01df A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:63:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x015a  */
    /* JADX WARN: Code duplicated, block: B:66:0x016e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0177  */
    /* JADX WARN: Code duplicated, block: B:69:0x0183  */
    /* JADX WARN: Code duplicated, block: B:71:0x018d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:98:0x028e  */
    public static final void a(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z, C7639sQ c7639sQ, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        Context context;
        Object objQ;
        Object obj;
        H53 h53;
        InterfaceC6123mk1 interfaceC6123mk1;
        Object objI;
        Object objI2;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object objI3;
        InterfaceC6123mk1 interfaceC6123mk3;
        Object objI4;
        Object objQ2;
        boolean zG;
        Object objQ3;
        String string;
        StringBuilder sb;
        int length;
        int i4;
        String string2;
        ArrayList arrayList;
        FS fs;
        String str;
        StringBuilder sb2;
        String str2;
        int length2;
        int i5;
        char cCharAt;
        char cCharAt2;
        boolean z4;
        boolean z5;
        BO1 bo1V;
        c7639sQ.d0(-1126124396);
        int i6 = (i & 14) == 0 ? (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i6 |= c7639sQ.i(interfaceC0139Bi0) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 896) == 0) {
                z2 = z;
                i6 |= c7639sQ.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i3 = i6;
            if ((i3 & 731) == 146 || !c7639sQ.F()) {
                if (i7 != 0) {
                    z3 = false;
                } else {
                    z3 = z2;
                }
                context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
                c7639sQ.b0(1230112668);
                objQ = c7639sQ.Q();
                obj = C6300nQ.a;
                h53 = H53.Y;
                if (objQ == obj) {
                    if (AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objQ = AbstractC1329Mu.b(z5, h53, c7639sQ);
                }
                interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
                objI = AbstractC9355yo2.i(1230115295, c7639sQ, false);
                if (objI == obj) {
                    objI = T03.h(Boolean.FALSE, h53);
                    c7639sQ.l0(objI);
                }
                InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI;
                objI2 = AbstractC9355yo2.i(1230117092, c7639sQ, false);
                if (objI2 == obj) {
                    objI2 = T03.h(Q50.O, h53);
                    c7639sQ.l0(objI2);
                }
                interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
                objI3 = AbstractC9355yo2.i(1230119900, c7639sQ, false);
                if (objI3 == obj) {
                    objI3 = T03.h("", h53);
                    c7639sQ.l0(objI3);
                }
                interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
                objI4 = AbstractC9355yo2.i(1230124230, c7639sQ, false);
                if (objI4 == obj) {
                    objI4 = AbstractC3708dj.h(c7639sQ);
                }
                C2628Zg2 c2628Zg2 = (C2628Zg2) objI4;
                c7639sQ.r(false);
                I2 i8 = new I2(6);
                c7639sQ.b0(1230129491);
                objQ2 = c7639sQ.Q();
                if (objQ2 == obj) {
                    objQ2 = new C7540s3(interfaceC6123mk1, 24);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                BU0 bu0G = AbstractC7837t83.g(i8, (InterfaceC0139Bi0) objQ2, c7639sQ, 56);
                BU0 bu0G2 = AbstractC7837t83.g(new I2(7), new A1(interfaceC0035Ai0, context, interfaceC0139Bi0), c7639sQ, 8);
                Boolean bool = (Boolean) interfaceC6123mk1.getValue();
                bool.getClass();
                A03.e(c7639sQ, new C9255yS(null, interfaceC6123mk1, interfaceC6123mk4, interfaceC6123mk2, context), bool);
                Object obj2 = (String) interfaceC6123mk3.getValue();
                Object obj3 = (List) interfaceC6123mk2.getValue();
                c7639sQ.b0(1230183053);
                zG = c7639sQ.g(obj2) | c7639sQ.g(obj3);
                objQ3 = c7639sQ.Q();
                if (zG || objQ3 == obj) {
                    string = AbstractC5868ln2.s0((String) interfaceC6123mk3.getValue()).toString();
                    if (string.length() == 0) {
                        objQ3 = (List) interfaceC6123mk2.getValue();
                    } else {
                        sb = new StringBuilder();
                        length = string.length();
                        for (i4 = 0; i4 < length; i4++) {
                            cCharAt2 = string.charAt(i4);
                            if (Character.isDigit(cCharAt2)) {
                                sb.append(cCharAt2);
                            }
                        }
                        string2 = sb.toString();
                        List list = (List) interfaceC6123mk2.getValue();
                        arrayList = new ArrayList();
                        for (Object obj4 : list) {
                            fs = (FS) obj4;
                            if (AbstractC5868ln2.x(fs.a, string, true)) {
                                str = string;
                            } else {
                                if (string2.length() > 0) {
                                    sb2 = new StringBuilder();
                                    str2 = fs.b;
                                    length2 = str2.length();
                                    i5 = 0;
                                    while (i5 < length2) {
                                        String str3 = string;
                                        cCharAt = str2.charAt(i5);
                                        if (Character.isDigit(cCharAt)) {
                                            sb2.append(cCharAt);
                                        }
                                        i5++;
                                        string = str3;
                                    }
                                    str = string;
                                    if (AbstractC5868ln2.x(sb2.toString(), string2, false)) {
                                    }
                                } else {
                                    str = string;
                                }
                                string = str;
                            }
                            arrayList.add(obj4);
                            string = str;
                        }
                        objQ3 = arrayList;
                    }
                    c7639sQ.l0(objQ3);
                }
                c7639sQ.r(false);
                Q93.a(interfaceC0035Ai0, ZF2.m(227682524, c7639sQ, new C0694Gr(z3, c2628Zg2, interfaceC0139Bi0, interfaceC0035Ai0, interfaceC6123mk2)), null, ZF2.m(-1560187298, c7639sQ, new C5933m3(8, interfaceC0035Ai0)), null, ZF2.m(946910176, c7639sQ, new C1110Kr(z3, 2)), ZF2.m(52975265, c7639sQ, new CS((List) objQ3, z3, c2628Zg2, interfaceC6123mk1, bu0G, bu0G2, interfaceC6123mk4, interfaceC6123mk2, interfaceC6123mk3, interfaceC0139Bi0, interfaceC0035Ai0)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, (i3 & 14) | 1772592, 0, 16276);
                z4 = z3;
            } else {
                c7639sQ.V();
                z4 = z2;
            }
            bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new DS(interfaceC0035Ai0, interfaceC0139Bi0, z4, i, i2);
            }
        }
        i6 |= 384;
        z2 = z;
        i3 = i6;
        if ((i3 & 731) == 146) {
            if (i7 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1230112668);
            objQ = c7639sQ.Q();
            obj = C6300nQ.a;
            h53 = H53.Y;
            if (objQ == obj) {
                if (AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objQ = AbstractC1329Mu.b(z5, h53, c7639sQ);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            objI = AbstractC9355yo2.i(1230115295, c7639sQ, false);
            if (objI == obj) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI;
            objI2 = AbstractC9355yo2.i(1230117092, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h(Q50.O, h53);
                c7639sQ.l0(objI2);
            }
            interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            objI3 = AbstractC9355yo2.i(1230119900, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = T03.h("", h53);
                c7639sQ.l0(objI3);
            }
            interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            objI4 = AbstractC9355yo2.i(1230124230, c7639sQ, false);
            if (objI4 == obj) {
                objI4 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg3 = (C2628Zg2) objI4;
            c7639sQ.r(false);
            I2 i9 = new I2(6);
            c7639sQ.b0(1230129491);
            objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = new C7540s3(interfaceC6123mk1, 24);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            BU0 bu0G3 = AbstractC7837t83.g(i9, (InterfaceC0139Bi0) objQ2, c7639sQ, 56);
            BU0 bu0G4 = AbstractC7837t83.g(new I2(7), new A1(interfaceC0035Ai0, context, interfaceC0139Bi0), c7639sQ, 8);
            Boolean bool2 = (Boolean) interfaceC6123mk1.getValue();
            bool2.getClass();
            A03.e(c7639sQ, new C9255yS(null, interfaceC6123mk1, interfaceC6123mk5, interfaceC6123mk2, context), bool2);
            Object obj5 = (String) interfaceC6123mk3.getValue();
            Object obj6 = (List) interfaceC6123mk2.getValue();
            c7639sQ.b0(1230183053);
            zG = c7639sQ.g(obj5) | c7639sQ.g(obj6);
            objQ3 = c7639sQ.Q();
            if (zG) {
                string = AbstractC5868ln2.s0((String) interfaceC6123mk3.getValue()).toString();
                if (string.length() == 0) {
                    objQ3 = (List) interfaceC6123mk2.getValue();
                } else {
                    sb = new StringBuilder();
                    length = string.length();
                    while (i4 < length) {
                        cCharAt2 = string.charAt(i4);
                        if (Character.isDigit(cCharAt2)) {
                            sb.append(cCharAt2);
                        }
                    }
                    string2 = sb.toString();
                    List list2 = (List) interfaceC6123mk2.getValue();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        fs = (FS) obj4;
                        if (AbstractC5868ln2.x(fs.a, string, true)) {
                            if (string2.length() > 0) {
                                sb2 = new StringBuilder();
                                str2 = fs.b;
                                length2 = str2.length();
                                i5 = 0;
                                while (i5 < length2) {
                                    String str4 = string;
                                    cCharAt = str2.charAt(i5);
                                    if (Character.isDigit(cCharAt)) {
                                        sb2.append(cCharAt);
                                    }
                                    i5++;
                                    string = str4;
                                }
                                str = string;
                                if (AbstractC5868ln2.x(sb2.toString(), string2, false)) {
                                }
                            } else {
                                str = string;
                            }
                            string = str;
                        } else {
                            str = string;
                        }
                        arrayList.add(obj4);
                        string = str;
                    }
                    objQ3 = arrayList;
                }
                c7639sQ.l0(objQ3);
            } else {
                string = AbstractC5868ln2.s0((String) interfaceC6123mk3.getValue()).toString();
                if (string.length() == 0) {
                    objQ3 = (List) interfaceC6123mk2.getValue();
                } else {
                    sb = new StringBuilder();
                    length = string.length();
                    while (i4 < length) {
                        cCharAt2 = string.charAt(i4);
                        if (Character.isDigit(cCharAt2)) {
                            sb.append(cCharAt2);
                        }
                    }
                    string2 = sb.toString();
                    List list3 = (List) interfaceC6123mk2.getValue();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        fs = (FS) obj4;
                        if (AbstractC5868ln2.x(fs.a, string, true)) {
                            if (string2.length() > 0) {
                                sb2 = new StringBuilder();
                                str2 = fs.b;
                                length2 = str2.length();
                                i5 = 0;
                                while (i5 < length2) {
                                    String str5 = string;
                                    cCharAt = str2.charAt(i5);
                                    if (Character.isDigit(cCharAt)) {
                                        sb2.append(cCharAt);
                                    }
                                    i5++;
                                    string = str5;
                                }
                                str = string;
                                if (AbstractC5868ln2.x(sb2.toString(), string2, false)) {
                                }
                            } else {
                                str = string;
                            }
                            string = str;
                        } else {
                            str = string;
                        }
                        arrayList.add(obj4);
                        string = str;
                    }
                    objQ3 = arrayList;
                }
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            Q93.a(interfaceC0035Ai0, ZF2.m(227682524, c7639sQ, new C0694Gr(z3, c2628Zg3, interfaceC0139Bi0, interfaceC0035Ai0, interfaceC6123mk2)), null, ZF2.m(-1560187298, c7639sQ, new C5933m3(8, interfaceC0035Ai0)), null, ZF2.m(946910176, c7639sQ, new C1110Kr(z3, 2)), ZF2.m(52975265, c7639sQ, new CS((List) objQ3, z3, c2628Zg3, interfaceC6123mk1, bu0G3, bu0G4, interfaceC6123mk5, interfaceC6123mk2, interfaceC6123mk3, interfaceC0139Bi0, interfaceC0035Ai0)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, (i3 & 14) | 1772592, 0, 16276);
            z4 = z3;
        } else {
            if (i7 != 0) {
                z3 = false;
            } else {
                z3 = z2;
            }
            context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(1230112668);
            objQ = c7639sQ.Q();
            obj = C6300nQ.a;
            h53 = H53.Y;
            if (objQ == obj) {
                if (AbstractC4986iW.d(context, "android.permission.READ_CONTACTS") == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objQ = AbstractC1329Mu.b(z5, h53, c7639sQ);
            }
            interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            objI = AbstractC9355yo2.i(1230115295, c7639sQ, false);
            if (objI == obj) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI;
            objI2 = AbstractC9355yo2.i(1230117092, c7639sQ, false);
            if (objI2 == obj) {
                objI2 = T03.h(Q50.O, h53);
                c7639sQ.l0(objI2);
            }
            interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            objI3 = AbstractC9355yo2.i(1230119900, c7639sQ, false);
            if (objI3 == obj) {
                objI3 = T03.h("", h53);
                c7639sQ.l0(objI3);
            }
            interfaceC6123mk3 = (InterfaceC6123mk1) objI3;
            objI4 = AbstractC9355yo2.i(1230124230, c7639sQ, false);
            if (objI4 == obj) {
                objI4 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg4 = (C2628Zg2) objI4;
            c7639sQ.r(false);
            I2 i10 = new I2(6);
            c7639sQ.b0(1230129491);
            objQ2 = c7639sQ.Q();
            if (objQ2 == obj) {
                objQ2 = new C7540s3(interfaceC6123mk1, 24);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            BU0 bu0G5 = AbstractC7837t83.g(i10, (InterfaceC0139Bi0) objQ2, c7639sQ, 56);
            BU0 bu0G6 = AbstractC7837t83.g(new I2(7), new A1(interfaceC0035Ai0, context, interfaceC0139Bi0), c7639sQ, 8);
            Boolean bool3 = (Boolean) interfaceC6123mk1.getValue();
            bool3.getClass();
            A03.e(c7639sQ, new C9255yS(null, interfaceC6123mk1, interfaceC6123mk6, interfaceC6123mk2, context), bool3);
            Object obj7 = (String) interfaceC6123mk3.getValue();
            Object obj8 = (List) interfaceC6123mk2.getValue();
            c7639sQ.b0(1230183053);
            zG = c7639sQ.g(obj7) | c7639sQ.g(obj8);
            objQ3 = c7639sQ.Q();
            if (zG) {
                string = AbstractC5868ln2.s0((String) interfaceC6123mk3.getValue()).toString();
                if (string.length() == 0) {
                    objQ3 = (List) interfaceC6123mk2.getValue();
                } else {
                    sb = new StringBuilder();
                    length = string.length();
                    while (i4 < length) {
                        cCharAt2 = string.charAt(i4);
                        if (Character.isDigit(cCharAt2)) {
                            sb.append(cCharAt2);
                        }
                    }
                    string2 = sb.toString();
                    List list4 = (List) interfaceC6123mk2.getValue();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        fs = (FS) obj4;
                        if (AbstractC5868ln2.x(fs.a, string, true)) {
                            if (string2.length() > 0) {
                                sb2 = new StringBuilder();
                                str2 = fs.b;
                                length2 = str2.length();
                                i5 = 0;
                                while (i5 < length2) {
                                    String str6 = string;
                                    cCharAt = str2.charAt(i5);
                                    if (Character.isDigit(cCharAt)) {
                                        sb2.append(cCharAt);
                                    }
                                    i5++;
                                    string = str6;
                                }
                                str = string;
                                if (AbstractC5868ln2.x(sb2.toString(), string2, false)) {
                                }
                            } else {
                                str = string;
                            }
                            string = str;
                        } else {
                            str = string;
                        }
                        arrayList.add(obj4);
                        string = str;
                    }
                    objQ3 = arrayList;
                }
                c7639sQ.l0(objQ3);
            } else {
                string = AbstractC5868ln2.s0((String) interfaceC6123mk3.getValue()).toString();
                if (string.length() == 0) {
                    objQ3 = (List) interfaceC6123mk2.getValue();
                } else {
                    sb = new StringBuilder();
                    length = string.length();
                    while (i4 < length) {
                        cCharAt2 = string.charAt(i4);
                        if (Character.isDigit(cCharAt2)) {
                            sb.append(cCharAt2);
                        }
                    }
                    string2 = sb.toString();
                    List list5 = (List) interfaceC6123mk2.getValue();
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        fs = (FS) obj4;
                        if (AbstractC5868ln2.x(fs.a, string, true)) {
                            if (string2.length() > 0) {
                                sb2 = new StringBuilder();
                                str2 = fs.b;
                                length2 = str2.length();
                                i5 = 0;
                                while (i5 < length2) {
                                    String str7 = string;
                                    cCharAt = str2.charAt(i5);
                                    if (Character.isDigit(cCharAt)) {
                                        sb2.append(cCharAt);
                                    }
                                    i5++;
                                    string = str7;
                                }
                                str = string;
                                if (AbstractC5868ln2.x(sb2.toString(), string2, false)) {
                                }
                            } else {
                                str = string;
                            }
                            string = str;
                        } else {
                            str = string;
                        }
                        arrayList.add(obj4);
                        string = str;
                    }
                    objQ3 = arrayList;
                }
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            Q93.a(interfaceC0035Ai0, ZF2.m(227682524, c7639sQ, new C0694Gr(z3, c2628Zg4, interfaceC0139Bi0, interfaceC0035Ai0, interfaceC6123mk2)), null, ZF2.m(-1560187298, c7639sQ, new C5933m3(8, interfaceC0035Ai0)), null, ZF2.m(946910176, c7639sQ, new C1110Kr(z3, 2)), ZF2.m(52975265, c7639sQ, new CS((List) objQ3, z3, c2628Zg4, interfaceC6123mk1, bu0G5, bu0G6, interfaceC6123mk6, interfaceC6123mk2, interfaceC6123mk3, interfaceC0139Bi0, interfaceC0035Ai0)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, (i3 & 14) | 1772592, 0, 16276);
            z4 = z3;
        }
        bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new DS(interfaceC0035Ai0, interfaceC0139Bi0, z4, i, i2);
        }
    }

    public static final void b(FS fs, boolean z, boolean z2, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        long jB;
        String upperCase;
        long j;
        c7639sQ.d0(1834508753);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.g(fs) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.i(interfaceC0035Ai0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1O = a.o(androidx.compose.foundation.a.e(d.d(c2527Yh1, 1.0f), false, null, null, interfaceC0035Ai0, 7), 0.0f, 10, 1);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z3 = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ, mp, c3118bX1B);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.l(c2527Yh1, 34), RW1.a);
            if (z2) {
                C4506gi.a.a();
                jB = C4506gi.c().k;
            } else {
                C4506gi.a.a();
                jB = C8427vM.b(0.16f, C4506gi.c().k);
            }
            InterfaceC3170bi1 interfaceC3170bi1B = androidx.compose.foundation.a.b(interfaceC3170bi1A, jB, AbstractC5416k63.a);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.S, false);
            int i4 = c7639sQ.P;
            AB1 ab1N2 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1B);
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, interfaceC2611Zc1E);
            Ve3.g(c7639sQ, mp2, ab1N2);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                AbstractC6494o8.n(i4, c7639sQ, i4, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
            if (z2) {
                upperCase = "✓";
            } else {
                Character chF = AbstractC5868ln2.F(fs.a);
                upperCase = chF != null ? String.valueOf(chF.charValue()).toUpperCase(Locale.ROOT) : "?";
            }
            if (z2) {
                C4506gi.a.a();
                j = C4506gi.c().p;
            } else {
                C4506gi.a.a();
                j = C4506gi.c().k;
            }
            DA2.b(upperCase, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.L(), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 12));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            int i5 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
            if (!z3) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp, mmA);
            Ve3.g(c7639sQ, mp2, ab1N3);
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i5))) {
                AbstractC6494o8.n(i5, c7639sQ, i5, mp3);
            }
            Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            DA2.b(fs.a, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f), c7639sQ, 0, 0, 65530);
            c4506gi.a();
            DA2.b(fs.b, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ, 0, 0, 65530);
            c7639sQ.r(true);
            c7639sQ.b0(-1599794953);
            if (z && z2) {
                String strI = AbstractC5952m63.i(R.string.settings_safety_contacts_selected, c7639sQ);
                c4506gi.a();
                DA2.b(strI, null, C4506gi.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.R(), c7639sQ, 0, 0, 65530);
            }
            c7639sQ.r(false);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new ES(fs, z, z2, interfaceC0035Ai0, i);
        }
    }

    public static final String c(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = string.charAt(i);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        if (string2.length() == 0) {
            return "";
        }
        if (AbstractC8011tn2.u(string, "+", false)) {
            string2 = "+".concat(string2);
        }
        return string2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    public static boolean d(Context context) {
        Object nu1;
        Object nu2;
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            try {
                nu2 = Boolean.valueOf(Log.isLoggable("MayaLowRam", 2));
            } catch (Throwable th) {
                nu2 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj;
            }
            boolean z = true;
            if (!((Boolean) nu2).booleanValue()) {
                Object systemService = context.getApplicationContext().getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager == null) {
                    z = false;
                } else if (!activityManager.isLowRamDevice()) {
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManager.getMemoryInfo(memoryInfo);
                    long j = memoryInfo.totalMem;
                    if (1 > j || j >= 4718592000L) {
                        z = false;
                    }
                }
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        Boolean bool2 = (Boolean) nu1;
        boolean zBooleanValue = bool2.booleanValue();
        a = bool2;
        return zBooleanValue;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    public static Double e(Context context) {
        Object nu1;
        try {
            Object systemService = context.getApplicationContext().getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                long j = memoryInfo.totalMem;
                if (j > 0) {
                    nu1 = Double.valueOf(Math.round((j / 1.073741824E9d) * 10.0d) / 10.0d);
                }
                return (Double) (nu1 instanceof NU1 ? null : nu1);
            }
            nu1 = null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (Double) (nu1 instanceof NU1 ? null : nu1);
    }
}
