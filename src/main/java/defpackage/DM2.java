package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class DM2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Context S;
    public C5303jh T;
    public int U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ C7319rD W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DM2(Context context, C7319rD c7319rD, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = context;
        this.W = c7319rD;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DM2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DM2(this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:105:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:110:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:119:0x0216  */
    /* JADX WARN: Code duplicated, block: B:124:0x022f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0232  */
    /* JADX WARN: Code duplicated, block: B:128:0x0241  */
    /* JADX WARN: Code duplicated, block: B:131:0x024e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0263  */
    /* JADX WARN: Code duplicated, block: B:138:0x0270  */
    /* JADX WARN: Code duplicated, block: B:142:0x0283 A[LOOP:4: B:140:0x027d->B:142:0x0283, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:148:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02f5 A[EDGE_INSN: B:164:0x02f5->B:165:0x02f6 BREAK  A[LOOP:6: B:159:0x02df->B:163:0x02f2]] */
    /* JADX WARN: Code duplicated, block: B:169:0x0302 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x0304  */
    /* JADX WARN: Code duplicated, block: B:171:0x0306  */
    /* JADX WARN: Code duplicated, block: B:175:0x0315  */
    /* JADX WARN: Code duplicated, block: B:177:0x0318  */
    /* JADX WARN: Code duplicated, block: B:178:0x031a  */
    /* JADX WARN: Code duplicated, block: B:188:0x0332  */
    /* JADX WARN: Code duplicated, block: B:190:0x0335  */
    /* JADX WARN: Code duplicated, block: B:191:0x0338  */
    /* JADX WARN: Code duplicated, block: B:193:0x033b  */
    /* JADX WARN: Code duplicated, block: B:194:0x033e  */
    /* JADX WARN: Code duplicated, block: B:196:0x0341  */
    /* JADX WARN: Code duplicated, block: B:197:0x0344  */
    /* JADX WARN: Code duplicated, block: B:199:0x0348  */
    /* JADX WARN: Code duplicated, block: B:200:0x0352  */
    /* JADX WARN: Code duplicated, block: B:203:0x0361  */
    /* JADX WARN: Code duplicated, block: B:206:0x0390  */
    /* JADX WARN: Code duplicated, block: B:208:0x0393  */
    /* JADX WARN: Code duplicated, block: B:210:0x0396  */
    /* JADX WARN: Code duplicated, block: B:212:0x0399  */
    /* JADX WARN: Code duplicated, block: B:213:0x039c  */
    /* JADX WARN: Code duplicated, block: B:215:0x039e  */
    /* JADX WARN: Code duplicated, block: B:216:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:217:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:222:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:236:0x01f1 A[EDGE_INSN: B:236:0x01f1->B:116:0x01f1 BREAK  A[LOOP:0: B:91:0x01ad->B:115:0x01eb], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0225 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0210 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0273 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x02b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0170  */
    /* JADX WARN: Code duplicated, block: B:89:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x019f  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c3  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Context applicationContext;
        C5303jh c5303jhM;
        Object objH;
        Object nu1;
        String str;
        String strC;
        StringBuilder sb;
        int length;
        int i;
        char c;
        ArrayList<String> arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        Iterator it;
        List list;
        boolean z;
        char c2;
        int size;
        EnumC7052qD enumC7052qD;
        int i2;
        ArrayList arrayList4;
        int i3;
        Iterable iterableSingletonList;
        char cCharAt;
        Integer num;
        EnumC7906tP2 enumC7906tP2;
        String str2;
        int i4;
        int i5;
        int i6;
        String str3;
        C8434vN2 c8434vN2;
        String strH;
        char cCharAt2;
        int i7;
        Object nu2;
        float[] fArrNativeRunLogprobs;
        XU xu = XU.O;
        int i8 = this.U;
        if (i8 == 0) {
            Gg3.i(obj);
            applicationContext = this.V.getApplicationContext();
            c5303jhM = C5303jh.b.m(applicationContext);
            if (c5303jhM.a.getInt("voice_strikes", 0) >= 5) {
                return EnumC7906tP2.Z;
            }
            this.S = applicationContext;
            this.T = c5303jhM;
            this.U = 1;
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new EM2(applicationContext, null), this);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C5303jh c5303jh = this.T;
            applicationContext = this.S;
            Gg3.i(obj);
            objH = obj;
            c5303jhM = c5303jh;
        }
        int iOrdinal = ((CM2) objH).ordinal();
        EnumC7906tP2 enumC7906tP3 = EnumC7906tP2.S;
        if (iOrdinal == 1) {
            return enumC7906tP3;
        }
        if (iOrdinal == 2) {
            return EnumC7906tP2.P;
        }
        EnumC7906tP2 enumC7906tP4 = EnumC7906tP2.Q;
        if (iOrdinal == 3) {
            return enumC7906tP4;
        }
        EnumC7906tP2 enumC7906tP5 = EnumC7906tP2.R;
        if (iOrdinal == 4) {
            return enumC7906tP5;
        }
        float[] fArrA = AbstractC0575Fn0.a(applicationContext, 5);
        if (fArrA == null) {
            return enumC7906tP3;
        }
        float[] fArrB = C2912ak2.d.k(applicationContext).b(fArrA);
        if (fArrB.length < 16000) {
            String str4 = "too_short voiced_s=" + (fArrB.length / 16000.0f);
            File file = AbstractC3806e6.a;
            PU1.f("APPLOCK voice ", str4);
            return EnumC7906tP2.T;
        }
        C7898tN2 c7898tN2B = C9238yN2.B(fArrB, true);
        try {
            Context applicationContext2 = applicationContext.getApplicationContext();
            C7191qj1 c7191qj1 = C7191qj1.T;
            C0083Au0 c0083Au0 = C0083Au0.o;
            if (c0083Au0.g(applicationContext2)) {
                try {
                    JSONObject jSONObject = new JSONObject(AbstractC3946ed0.m(new File(c0083Au0.c(applicationContext2), c0083Au0.c)));
                    nu2 = new C9645zu0(jSONObject.optString("version"), jSONObject.getInt("blank"));
                } catch (Throwable th) {
                    nu2 = new NU1(th);
                }
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                C9645zu0 c9645zu0 = (C9645zu0) nu2;
                if (c9645zu0 != null) {
                    int i9 = c9645zu0.b;
                    byte[] bArr = AbstractC1123Ku0.a;
                    ArrayList arrayListE = AbstractC1123Ku0.e(AbstractC3946ed0.m(new File(c0083Au0.c(applicationContext2), "pieces.tsv")));
                    if (!arrayListE.isEmpty()) {
                        long jT = c7191qj1.t(applicationContext2, c0083Au0, c9645zu0);
                        if (jT != 0) {
                            float[] fArrCopyOf = Arrays.copyOf(fArrA, fArrA.length);
                            float fC = Ue3.c(fArrCopyOf, Ue3.h(fArrCopyOf));
                            if (fC != 1.0f) {
                                int length2 = fArrCopyOf.length;
                                for (int i10 = 0; i10 < length2; i10++) {
                                    fArrCopyOf[i10] = fArrCopyOf[i10] * fC;
                                }
                            }
                            if (!HunterSttNative.nativeHasLogprobs(jT) || (fArrNativeRunLogprobs = HunterSttNative.nativeRunLogprobs(jT, fArrCopyOf)) == null) {
                                nu1 = null;
                            } else {
                                boolean z2 = AbstractC1123Ku0.b(fArrNativeRunLogprobs, i9, arrayListE) > 0.7f;
                                C0915Iu0 c0915Iu0D = AbstractC1123Ku0.d(fArrNativeRunLogprobs, i9, arrayListE, new C1019Ju0(z2 ? (byte) 2 : (byte) 3, 3.0f));
                                C0915Iu0 c0915Iu0A = c0915Iu0D != null ? C0915Iu0.a(c0915Iu0D, null, z2, null, 0, 55) : null;
                                if (c0915Iu0A != null) {
                                    nu1 = c0915Iu0A.a;
                                } else {
                                    nu1 = null;
                                }
                            }
                            if (nu1 == null) {
                                int[] iArrNativeRun = HunterSttNative.nativeRun(jT, fArrCopyOf, i9);
                                nu1 = iArrNativeRun != null ? AbstractC1123Ku0.c(iArrNativeRun, arrayListE) : null;
                            }
                        }
                        Throwable thA = OU1.a(nu1);
                        if (thA != null) {
                            File file2 = AbstractC3806e6.a;
                            AbstractC1258Mc0.m("APPLOCK ear failed ", thA);
                        }
                        if (nu1 instanceof NU1) {
                            nu1 = null;
                        }
                        str = (String) nu1;
                        if (str == null) {
                            return enumC7906tP5;
                        }
                        strC = AbstractC7587sD.c(str);
                        sb = new StringBuilder();
                        length = strC.length();
                        i = 0;
                        while (true) {
                            c = ' ';
                            if (i < length) {
                                break;
                            }
                            cCharAt2 = strC.charAt(i);
                            if ('0' <= cCharAt2 || cCharAt2 >= ':') {
                                if (2406 > cCharAt2 && cCharAt2 < 2416) {
                                    i7 = cCharAt2 - 2358;
                                } else if (2534 > cCharAt2 && cCharAt2 < 2544) {
                                    i7 = cCharAt2 - 2486;
                                } else if (Character.isLetter(cCharAt2) || Character.getType(cCharAt2) == 6 || Character.getType(cCharAt2) == 8) {
                                    c = cCharAt2;
                                }
                                c = (char) i7;
                            } else {
                                c = cCharAt2;
                            }
                            sb.append(c);
                            i++;
                        }
                        List listD0 = AbstractC5868ln2.d0(AbstractC2951au1.g("(?<=\\d)(?=\\D)|(?<=\\D)(?=\\d)", sb.toString(), " "), new char[]{' '}, 0, 6);
                        arrayList = new ArrayList();
                        for (Object obj2 : listD0) {
                            if (!AbstractC8011tn2.o((String) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        if (arrayList.isEmpty()) {
                            c2 = 2;
                        } else {
                            arrayList2 = new ArrayList();
                            for (String str5 : arrayList) {
                                i2 = 0;
                                while (true) {
                                    if (i2 < str5.length()) {
                                        arrayList4 = new ArrayList(str5.length());
                                        for (i3 = 0; i3 < str5.length(); i3++) {
                                            arrayList4.add(Integer.valueOf(str5.charAt(i3) - '0'));
                                        }
                                        iterableSingletonList = arrayList4;
                                        break;
                                    }
                                    cCharAt = str5.charAt(i2);
                                    if ('0' <= cCharAt || cCharAt >= ':') {
                                        num = (Integer) AbstractC7587sD.b.get(str5);
                                        if (num != null) {
                                            iterableSingletonList = Q50.O;
                                            break;
                                        }
                                        iterableSingletonList = Collections.singletonList(Integer.valueOf(num.intValue()));
                                        break;
                                    }
                                    i2++;
                                }
                                AbstractC8159uM.u(iterableSingletonList, arrayList2);
                            }
                            arrayList3 = new ArrayList();
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                enumC7052qD = (EnumC7052qD) AbstractC7587sD.c.get((String) it.next());
                                if (enumC7052qD != null) {
                                    arrayList3.add(enumC7052qD);
                                }
                            }
                            Set setT0 = AbstractC6552oM.t0(arrayList3);
                            C7319rD c7319rD = this.W;
                            list = c7319rD.a;
                            if (list.isEmpty() || arrayList2.size() < list.size() || (size = arrayList2.size() - list.size()) < 0) {
                                z = false;
                                break;
                            }
                            int i11 = 0;
                            while (true) {
                                if (AbstractC2894ag3.b(arrayList2.subList(i11, list.size() + i11), list)) {
                                    z = true;
                                    break;
                                }
                                if (i11 == size) {
                                    z = false;
                                    break;
                                }
                                i11++;
                            }
                            boolean zContains = setT0.contains(c7319rD.b);
                            if (!z && zContains) {
                                c2 = 1;
                            } else if (z) {
                                c2 = 4;
                            } else {
                                c2 = 3;
                            }
                        }
                        boolean zA = c7898tN2B.a();
                        enumC7906tP2 = EnumC7906tP2.V;
                        str2 = c7898tN2B.b;
                        i4 = c7898tN2B.h;
                        if (i4 != 5) {
                            if (i4 == 3) {
                                enumC7906tP4 = enumC7906tP2;
                            } else {
                                enumC7906tP4 = EnumC7906tP2.U;
                                if (i4 == 1 && (str2.equals("boss") || !zA)) {
                                    if (!str2.equals("boss")) {
                                        enumC7906tP4 = enumC7906tP2;
                                    } else if (c2 == 2) {
                                        enumC7906tP4 = EnumC7906tP2.Y;
                                    } else if (c2 == 3) {
                                        enumC7906tP4 = EnumC7906tP2.W;
                                    } else if (c2 == 4) {
                                        enumC7906tP4 = EnumC7906tP2.X;
                                    } else {
                                        enumC7906tP4 = EnumC7906tP2.O;
                                    }
                                }
                            }
                        }
                        if (enumC7906tP4 == enumC7906tP2) {
                            i5 = 0;
                            i6 = c5303jhM.a.getInt("voice_strikes", 0) + 1;
                        } else {
                            i5 = 0;
                            i6 = c5303jhM.a.getInt("voice_strikes", 0);
                        }
                        if (i6 != c5303jhM.a.getInt("voice_strikes", i5)) {
                            c5303jhM.a.edit().putInt("voice_strikes", i6).commit();
                        }
                        String strName = enumC7906tP4.name();
                        Locale locale = Locale.ROOT;
                        String lowerCase = strName.toLowerCase(locale);
                        String str6 = String.format("%.2f", Arrays.copyOf(new Object[]{new Float(c7898tN2B.c)}, 1));
                        if (c2 != 1) {
                            str3 = "MATCH";
                        } else if (c2 != 2) {
                            str3 = "NOTHING";
                        } else if (c2 != 3) {
                            str3 = "WRONG_DIGITS";
                        } else {
                            if (c2 == 4) {
                                throw null;
                            }
                            str3 = "WRONG_COLOUR";
                        }
                        String lowerCase2 = str3.toLowerCase(locale);
                        c8434vN2 = c7898tN2B.j;
                        if (c8434vN2 != null || (strH = AbstractC1329Mu.h(" tie=", c8434vN2.a())) == null) {
                            strH = "";
                        }
                        StringBuilder sbB = AbstractC2868ab2.b("outcome=", lowerCase, " conf=");
                        sbB.append(AbstractC7055qD2.v(i4));
                        sbB.append(" role=");
                        sbB.append(str2);
                        sbB.append(" score=");
                        AbstractC0707Gu0.p(sbB, str6, " heard=", lowerCase2, " strikes=");
                        String strL = AbstractC3708dj.l(sbB, i6, strH);
                        File file3 = AbstractC3806e6.a;
                        PU1.f("APPLOCK voice ", strL);
                        return enumC7906tP4;
                    }
                }
            }
            str = null;
        } catch (Throwable th2) {
            nu1 = new NU1(th2);
        }
        if (str == null) {
            return enumC7906tP5;
        }
        strC = AbstractC7587sD.c(str);
        sb = new StringBuilder();
        length = strC.length();
        i = 0;
        while (true) {
            c = ' ';
            if (i < length) {
                break;
                break;
            }
            cCharAt2 = strC.charAt(i);
            if ('0' <= cCharAt2) {
                if (2406 > cCharAt2) {
                    if (2534 > cCharAt2) {
                    }
                    if (Character.isLetter(cCharAt2)) {
                        c = cCharAt2;
                    } else {
                        c = cCharAt2;
                    }
                } else {
                    if (2534 > cCharAt2) {
                    }
                    if (Character.isLetter(cCharAt2)) {
                        c = cCharAt2;
                    } else {
                        c = cCharAt2;
                    }
                }
            } else if (2406 > cCharAt2) {
                if (2534 > cCharAt2) {
                }
                if (Character.isLetter(cCharAt2)) {
                    c = cCharAt2;
                } else {
                    c = cCharAt2;
                }
            } else {
                if (2534 > cCharAt2) {
                }
                if (Character.isLetter(cCharAt2)) {
                    c = cCharAt2;
                } else {
                    c = cCharAt2;
                }
            }
            sb.append(c);
            i++;
        }
        List listD1 = AbstractC5868ln2.d0(AbstractC2951au1.g("(?<=\\d)(?=\\D)|(?<=\\D)(?=\\d)", sb.toString(), " "), new char[]{' '}, 0, 6);
        arrayList = new ArrayList();
        while (r0.hasNext()) {
            if (!AbstractC8011tn2.o((String) obj2)) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.isEmpty()) {
            c2 = 2;
        } else {
            arrayList2 = new ArrayList();
            while (r4.hasNext()) {
                i2 = 0;
                while (true) {
                    if (i2 < str5.length()) {
                        arrayList4 = new ArrayList(str5.length());
                        while (i3 < str5.length()) {
                            arrayList4.add(Integer.valueOf(str5.charAt(i3) - '0'));
                        }
                        iterableSingletonList = arrayList4;
                        break;
                        break;
                    }
                    cCharAt = str5.charAt(i2);
                    if ('0' <= cCharAt) {
                    }
                    num = (Integer) AbstractC7587sD.b.get(str5);
                    if (num != null) {
                        iterableSingletonList = Q50.O;
                        break;
                        break;
                    }
                    iterableSingletonList = Collections.singletonList(Integer.valueOf(num.intValue()));
                    break;
                    break;
                    AbstractC8159uM.u(iterableSingletonList, arrayList2);
                    i2++;
                }
            }
            arrayList3 = new ArrayList();
            it = arrayList.iterator();
            while (it.hasNext()) {
                enumC7052qD = (EnumC7052qD) AbstractC7587sD.c.get((String) it.next());
                if (enumC7052qD != null) {
                    arrayList3.add(enumC7052qD);
                }
            }
            Set setT1 = AbstractC6552oM.t0(arrayList3);
            C7319rD c7319rD2 = this.W;
            list = c7319rD2.a;
            if (list.isEmpty()) {
                z = false;
                break;
            }
            z = false;
            break;
            boolean zContains2 = setT1.contains(c7319rD2.b);
            if (!z) {
                if (z) {
                    c2 = 3;
                } else {
                    c2 = 4;
                }
            } else if (z) {
                c2 = 3;
            } else {
                c2 = 4;
            }
        }
        boolean zA2 = c7898tN2B.a();
        enumC7906tP2 = EnumC7906tP2.V;
        str2 = c7898tN2B.b;
        i4 = c7898tN2B.h;
        if (i4 != 5) {
            if (i4 == 3) {
                enumC7906tP4 = enumC7906tP2;
            } else {
                enumC7906tP4 = EnumC7906tP2.U;
                if (i4 == 1) {
                    if (!str2.equals("boss")) {
                        enumC7906tP4 = enumC7906tP2;
                    } else if (c2 == 2) {
                        enumC7906tP4 = EnumC7906tP2.Y;
                    } else if (c2 == 3) {
                        enumC7906tP4 = EnumC7906tP2.W;
                    } else if (c2 == 4) {
                        enumC7906tP4 = EnumC7906tP2.X;
                    } else {
                        enumC7906tP4 = EnumC7906tP2.O;
                    }
                }
            }
        }
        if (enumC7906tP4 == enumC7906tP2) {
            i5 = 0;
            i6 = c5303jhM.a.getInt("voice_strikes", 0) + 1;
        } else {
            i5 = 0;
            i6 = c5303jhM.a.getInt("voice_strikes", 0);
        }
        if (i6 != c5303jhM.a.getInt("voice_strikes", i5)) {
            c5303jhM.a.edit().putInt("voice_strikes", i6).commit();
        }
        String strName2 = enumC7906tP4.name();
        Locale locale2 = Locale.ROOT;
        String lowerCase3 = strName2.toLowerCase(locale2);
        String str7 = String.format("%.2f", Arrays.copyOf(new Object[]{new Float(c7898tN2B.c)}, 1));
        if (c2 != 1) {
            str3 = "MATCH";
        } else if (c2 != 2) {
            str3 = "NOTHING";
        } else if (c2 != 3) {
            str3 = "WRONG_DIGITS";
        } else {
            if (c2 == 4) {
                throw null;
            }
            str3 = "WRONG_COLOUR";
        }
        String lowerCase4 = str3.toLowerCase(locale2);
        c8434vN2 = c7898tN2B.j;
        if (c8434vN2 != null) {
            strH = "";
        } else {
            strH = "";
        }
        StringBuilder sbB2 = AbstractC2868ab2.b("outcome=", lowerCase3, " conf=");
        sbB2.append(AbstractC7055qD2.v(i4));
        sbB2.append(" role=");
        sbB2.append(str2);
        sbB2.append(" score=");
        AbstractC0707Gu0.p(sbB2, str7, " heard=", lowerCase4, " strikes=");
        String strL2 = AbstractC3708dj.l(sbB2, i6, strH);
        File file4 = AbstractC3806e6.a;
        PU1.f("APPLOCK voice ", strL2);
        return enumC7906tP4;
    }
}
