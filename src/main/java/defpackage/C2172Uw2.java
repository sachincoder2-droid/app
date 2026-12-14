package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Uw2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2172Uw2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C7787sy2 S;
    public int T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C0717Gw2 V;
    public final /* synthetic */ C4959iP0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2172Uw2(boolean z, C0717Gw2 c0717Gw2, C4959iP0 c4959iP0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = z;
        this.V = c0717Gw2;
        this.W = c4959iP0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2172Uw2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2172Uw2(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:108:0x0201  */
    /* JADX WARN: Code duplicated, block: B:109:0x0204  */
    /* JADX WARN: Code duplicated, block: B:118:0x0228 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x0231  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:52:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:71:0x017f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0186  */
    /* JADX WARN: Code duplicated, block: B:75:0x0189  */
    /* JADX WARN: Code duplicated, block: B:78:0x0191  */
    /* JADX WARN: Code duplicated, block: B:79:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0196  */
    /* JADX WARN: Code duplicated, block: B:81:0x0199  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ef A[Catch: all -> 0x01f5, TRY_LEAVE, TryCatch #0 {, blocks: (B:96:0x01e7, B:98:0x01ef), top: B:126:0x01e7 }] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        String str;
        C7787sy2 c7787sy2J;
        AbstractC0517Ey2 abstractC0517Ey2;
        C9395yy2 c9395yy2;
        C5225jP0 c5225jP0;
        String str2;
        String str3;
        String strC;
        EnumC0925Iw2 enumC0925Iw2;
        LinkedHashMap linkedHashMap;
        C0717Gw2 c0717Gw2;
        C4959iP0 c4959iP0;
        Iterator it;
        Object next;
        String str4;
        ArrayList arrayList;
        String str5;
        ArrayList arrayList2;
        Iterator it2;
        ArrayList arrayList3;
        Integer numJ;
        int iK;
        C5911ly1 c5911ly1;
        XU xu = XU.O;
        int i = this.T;
        if (i != 0) {
            if (i == 1) {
                c7787sy2J = this.S;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            if (this.V.a() && this.V.o == EnumC0925Iw2.Q) {
                this.V.o = EnumC0925Iw2.R;
                C2276Vw2 c2276Vw2 = C2276Vw2.a;
                C2276Vw2.e();
                C2276Vw2.i();
            }
            return UG2.a;
        }
        Gg3.i(obj);
        Context context = C2276Vw2.f;
        if (context == null) {
            return UG2.a;
        }
        char c = this.U ? (char) 2 : (char) 1;
        C1556Oy2 c1556Oy2 = C1556Oy2.a;
        String str6 = this.V.b;
        StringBuilder sbB = AbstractC2868ab2.b("t=", str6, "\nf=\"");
        sbB.append("${TMPDIR:-/data/data/com.termux/files/usr/tmp}/maya-run-" + str6 + ".pid");
        sbB.append("\"\nsh=$(cat \"$f\" 2>/dev/null); case \"$sh\" in ''|*[!0-9]*) sh=\"\" ;; esac\n[ -n \"$sh\" ] && ! kill -0 \"$sh\" 2>/dev/null && sh=\"\"\nkids=$(grep -lsz -x \"MAYA_RUN=$t\" /proc/[0-9]*/environ 2>/dev/null | cut -d/ -f3 | tr '\n' ' ')\nsent=\"\"\nfor p in $sh $kids; do\n  [ \"$p\" = \"$$\" ] && continue\n  case \",$sent\" in *,$p,*) continue ;; esac\n  kill -s ");
        if (c == 1) {
            str = "INT";
        } else {
            if (c != 2) {
                throw null;
            }
            str = "KILL";
        }
        sbB.append(str);
        sbB.append(" \"$p\" 2>/dev/null && sent=\"$sent$p,\"\ndone\nMAYA_RUN=self-$t sleep 5 > /dev/null 2>&1 &\nsp=$!\nscan=broken; grep -qsz -x \"MAYA_RUN=self-$t\" \"/proc/$sp/environ\" 2>/dev/null && scan=ok\nkill \"$sp\" 2>/dev/null\necho \"MAYA_STOP sent=${sent:-none} scan=$scan\"\n");
        c7787sy2J = C1556Oy2.j(context, sbB.toString());
        if (c7787sy2J != null) {
            this.S = c7787sy2J;
            this.T = 1;
            obj = c1556Oy2.b(c7787sy2J, 8000L, this);
            if (obj == xu) {
                return xu;
            }
        } else {
            abstractC0517Ey2 = null;
        }
        if (abstractC0517Ey2 instanceof C9395yy2) {
            c9395yy2 = (C9395yy2) abstractC0517Ey2;
        } else {
            c9395yy2 = null;
        }
        if (c9395yy2 != null) {
            it = AbstractC5868ln2.d0(AbstractC8011tn2.r(c9395yy2.a, "\r", "", false), new char[]{'\n'}, 0, 6).iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC8011tn2.u((String) next, "MAYA_STOP ", false));
            str4 = (String) next;
            if (str4 == null) {
                c5225jP0 = null;
            } else {
                List<String> listD0 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(AbstractC5868ln2.X("MAYA_STOP", str4)).toString(), new char[]{' '}, 0, 6);
                arrayList = new ArrayList();
                for (String str7 : listD0) {
                    iK = AbstractC5868ln2.K(str7, '=', 0, false, 6);
                    if (iK > 0) {
                        c5911ly1 = new C5911ly1(str7.substring(0, iK), str7.substring(iK + 1));
                    } else {
                        c5911ly1 = null;
                    }
                    if (c5911ly1 != null) {
                        arrayList.add(c5911ly1);
                    }
                }
                Map mapK = PU0.k(arrayList);
                str5 = (String) mapK.get("sent");
                if (str5 == null) {
                    str5 = "";
                }
                List listD1 = AbstractC5868ln2.d0(str5, new char[]{','}, 0, 6);
                arrayList2 = new ArrayList();
                it2 = listD1.iterator();
                while (it2.hasNext()) {
                    numJ = AbstractC7743sn2.j(10, (String) it2.next());
                    if (numJ != null) {
                        arrayList2.add(numJ);
                    }
                }
                arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (((Number) obj2).intValue() > 1) {
                        arrayList3.add(obj2);
                    }
                }
                c5225jP0 = new C5225jP0(arrayList3, AbstractC2894ag3.b(mapK.get("scan"), "ok"));
            }
        } else {
            c5225jP0 = null;
        }
        File file = AbstractC3806e6.a;
        if (this.U) {
            str2 = "force";
        } else {
            str2 = "interrupt";
        }
        int i2 = this.V.a;
        if (c7787sy2J == null) {
            strC = "not_sent";
        } else if (c5225jP0 == null) {
            strC = "no_answer";
        } else {
            int size = c5225jP0.a.size();
            if (c5225jP0.b) {
                str3 = "ok";
            } else {
                str3 = "broken";
            }
            strC = AbstractC6079mb1.c(size, "sent=", " scan=", str3);
        }
        AbstractC0094Ax.y(AbstractC1329Mu.l("TERMINAL stop ", i2, str2, " seq=", " "), strC);
        if (this.V.a()) {
            if (c5225jP0 == null) {
                this.V.o = EnumC0925Iw2.V;
            } else if (c5225jP0.a.isEmpty()) {
                this.V.o = EnumC0925Iw2.U;
                if (c5225jP0.b) {
                    linkedHashMap = C2276Vw2.e;
                    c0717Gw2 = this.V;
                    c4959iP0 = this.W;
                    synchronized (linkedHashMap) {
                        if (linkedHashMap.get(c0717Gw2.b) == c4959iP0) {
                            linkedHashMap.remove(c0717Gw2.b);
                        }
                    }
                }
            } else {
                C0717Gw2 c0717Gw3 = this.V;
                if (this.U) {
                    enumC0925Iw2 = EnumC0925Iw2.T;
                } else {
                    enumC0925Iw2 = EnumC0925Iw2.Q;
                }
                c0717Gw3.o = enumC0925Iw2;
            }
        }
        C2276Vw2 c2276Vw3 = C2276Vw2.a;
        C2276Vw2.e();
        if (!this.U && c5225jP0 != null && (!c5225jP0.a.isEmpty())) {
            this.S = null;
            this.T = 2;
            if (R03.b(3000L, this) == xu) {
                return xu;
            }
            if (this.V.a()) {
                this.V.o = EnumC0925Iw2.R;
                C2276Vw2 c2276Vw4 = C2276Vw2.a;
                C2276Vw2.e();
                C2276Vw2.i();
            }
        }
        return UG2.a;
        abstractC0517Ey2 = (AbstractC0517Ey2) obj;
        if (abstractC0517Ey2 instanceof C9395yy2) {
            c9395yy2 = (C9395yy2) abstractC0517Ey2;
        } else {
            c9395yy2 = null;
        }
        if (c9395yy2 != null) {
            it = AbstractC5868ln2.d0(AbstractC8011tn2.r(c9395yy2.a, "\r", "", false), new char[]{'\n'}, 0, 6).iterator();
            do {
                if (it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC8011tn2.u((String) next, "MAYA_STOP ", false));
            str4 = (String) next;
            if (str4 == null) {
                c5225jP0 = null;
            } else {
                List<String> listD2 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(AbstractC5868ln2.X("MAYA_STOP", str4)).toString(), new char[]{' '}, 0, 6);
                arrayList = new ArrayList();
                while (r13.hasNext()) {
                    iK = AbstractC5868ln2.K(str7, '=', 0, false, 6);
                    if (iK > 0) {
                        c5911ly1 = new C5911ly1(str7.substring(0, iK), str7.substring(iK + 1));
                    } else {
                        c5911ly1 = null;
                    }
                    if (c5911ly1 != null) {
                        arrayList.add(c5911ly1);
                    }
                }
                Map mapK2 = PU0.k(arrayList);
                str5 = (String) mapK2.get("sent");
                if (str5 == null) {
                    str5 = "";
                }
                List listD3 = AbstractC5868ln2.d0(str5, new char[]{','}, 0, 6);
                arrayList2 = new ArrayList();
                it2 = listD3.iterator();
                while (it2.hasNext()) {
                    numJ = AbstractC7743sn2.j(10, (String) it2.next());
                    if (numJ != null) {
                        arrayList2.add(numJ);
                    }
                }
                arrayList3 = new ArrayList();
                while (r6.hasNext()) {
                    if (((Number) obj2).intValue() > 1) {
                        arrayList3.add(obj2);
                    }
                }
                c5225jP0 = new C5225jP0(arrayList3, AbstractC2894ag3.b(mapK2.get("scan"), "ok"));
            }
        } else {
            c5225jP0 = null;
        }
        File file2 = AbstractC3806e6.a;
        if (this.U) {
            str2 = "force";
        } else {
            str2 = "interrupt";
        }
        int i3 = this.V.a;
        if (c7787sy2J == null) {
            strC = "not_sent";
        } else if (c5225jP0 == null) {
            strC = "no_answer";
        } else {
            int size2 = c5225jP0.a.size();
            if (c5225jP0.b) {
                str3 = "ok";
            } else {
                str3 = "broken";
            }
            strC = AbstractC6079mb1.c(size2, "sent=", " scan=", str3);
        }
        AbstractC0094Ax.y(AbstractC1329Mu.l("TERMINAL stop ", i3, str2, " seq=", " "), strC);
        if (this.V.a()) {
            if (c5225jP0 == null) {
                this.V.o = EnumC0925Iw2.V;
            } else if (c5225jP0.a.isEmpty()) {
                this.V.o = EnumC0925Iw2.U;
                if (c5225jP0.b) {
                    linkedHashMap = C2276Vw2.e;
                    c0717Gw2 = this.V;
                    c4959iP0 = this.W;
                    synchronized (linkedHashMap) {
                        if (linkedHashMap.get(c0717Gw2.b) == c4959iP0) {
                            linkedHashMap.remove(c0717Gw2.b);
                        }
                    }
                }
            } else {
                C0717Gw2 c0717Gw4 = this.V;
                if (this.U) {
                    enumC0925Iw2 = EnumC0925Iw2.T;
                } else {
                    enumC0925Iw2 = EnumC0925Iw2.Q;
                }
                c0717Gw4.o = enumC0925Iw2;
            }
        }
        C2276Vw2 c2276Vw5 = C2276Vw2.a;
        C2276Vw2.e();
        if (!this.U) {
            this.S = null;
            this.T = 2;
            if (R03.b(3000L, this) == xu) {
                return xu;
            }
            if (this.V.a()) {
                this.V.o = EnumC0925Iw2.R;
                C2276Vw2 c2276Vw6 = C2276Vw2.a;
                C2276Vw2.e();
                C2276Vw2.i();
            }
        }
        return UG2.a;
    }
}
