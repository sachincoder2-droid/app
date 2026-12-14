package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: q10, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6996q10 implements InterfaceC3035bC2 {
    public static final LQ1 f = new LQ1("^(.{2,40}?)\\s*:-?\\s+(.+)$");
    public static final Set g = B52.i("resume", "cv", "biodata");
    public static final ConcurrentHashMap h = new ConcurrentHashMap();
    public final Context a;
    public final T00 b;
    public final C7398rW2 c;
    public final List d;
    public final CQ1 e;

    public C6996q10(Context context, String str) {
        this.a = context;
        this.b = new T00(context);
        List listE0 = AbstractC5868ln2.e0("", new String[]{","});
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listE0, 10));
        Iterator it = listE0.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        this.c = new C7398rW2(str, arrayList2);
        this.d = AbstractC6820pM.i("create_document", "update_document", "open_document", "list_documents", "read_document");
        this.e = new CQ1(3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x01aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x012d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0139  */
    /* JADX WARN: Code duplicated, block: B:59:0x0144  */
    /* JADX WARN: Code duplicated, block: B:62:0x014d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0157  */
    /* JADX WARN: Code duplicated, block: B:66:0x0160  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0175  */
    /* JADX WARN: Code duplicated, block: B:72:0x017d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0187  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ed  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object d(C6996q10 c6996q10, String str, String str2, String str3, String str4, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5924m10 c5924m10;
        C5766lQ1 c5766lQ1;
        String str5;
        String str6;
        String strC;
        Object objH;
        C6996q10 c6996q11;
        C5766lQ1 c5766lQ2;
        C6996q10 c6996q12;
        C5766lQ1 c5766lQ3;
        C5911ly1 c5911ly1;
        String str7;
        String str8;
        T00 t00;
        String str9;
        HashSet hashSet;
        File file;
        JSONObject jSONObject;
        boolean zI;
        String str10;
        c6996q10.getClass();
        if (interfaceC4174fU instanceof C5924m10) {
            c5924m10 = (C5924m10) interfaceC4174fU;
            int i = c5924m10.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5924m10.Y = i - Integer.MIN_VALUE;
            } else {
                c5924m10 = new C5924m10(c6996q10, interfaceC4174fU);
            }
        } else {
            c5924m10 = new C5924m10(c6996q10, interfaceC4174fU);
        }
        Object obj = c5924m10.W;
        XU xu = XU.O;
        int i2 = c5924m10.Y;
        if (i2 == 0) {
            Gg3.i(obj);
            c5766lQ1 = new C5766lQ1();
            c5766lQ1.O = str3;
            if (AbstractC8011tn2.o(str3) && (!AbstractC8011tn2.o(str4))) {
                C7398rW2 c7398rW2 = c6996q10.c;
                c5924m10.R = c6996q10;
                c5924m10.S = str;
                c5924m10.T = str2;
                c5924m10.U = c5766lQ1;
                c5924m10.V = c5766lQ1;
                c5924m10.Y = 1;
                c7398rW2.getClass();
                int iHashCode = str.hashCode();
                if (iHashCode != -934426579) {
                    if (iHashCode != 96948919) {
                        if (iHashCode == 456501163 && str.equals("powerpoint")) {
                            C3302cC2 c3302cC2 = C3302cC2.a;
                            strC = C3302cC2.c("documentPowerpoint", new C5911ly1("title", str2), new C5911ly1("description", str4));
                        } else {
                            C3302cC2 c3302cC3 = C3302cC2.a;
                            strC = C3302cC2.c("documentText", new C5911ly1("title", str2), new C5911ly1("description", str4));
                        }
                    } else if (str.equals("excel")) {
                        C3302cC2 c3302cC4 = C3302cC2.a;
                        strC = C3302cC2.c("documentExcel", new C5911ly1("title", str2), new C5911ly1("description", str4));
                    } else {
                        C3302cC2 c3302cC5 = C3302cC2.a;
                        strC = C3302cC2.c("documentText", new C5911ly1("title", str2), new C5911ly1("description", str4));
                    }
                } else if (str.equals("resume")) {
                    C3302cC2 c3302cC6 = C3302cC2.a;
                    strC = C3302cC2.c("documentResume", new C5911ly1("description", str4));
                } else {
                    C3302cC2 c3302cC7 = C3302cC2.a;
                    strC = C3302cC2.c("documentText", new C5911ly1("title", str2), new C5911ly1("description", str4));
                }
                String strG = strC != null ? AbstractC6136mn2.g(strC) : null;
                objH = strG == null ? null : AbstractC5030if3.h(AbstractC5651l00.b, new K00(c7398rW2, strG, null), c5924m10);
                if (objH == xu) {
                    return xu;
                }
                c6996q11 = c6996q10;
                c5766lQ2 = c5766lQ1;
            } else {
                str5 = str;
                str6 = str2;
                c6996q12 = c6996q10;
            }
            c5766lQ3 = c5766lQ1;
            if (AbstractC8011tn2.o((CharSequence) c5766lQ3.O)) {
                return AbstractC0094Ax.r("success", "message", "Document me kya likhun? thoda content ya description do.", false);
            }
            c6996q12.getClass();
            switch (str5) {
                case "resume":
                case "word":
                    c5911ly1 = new C5911ly1("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
                    break;
                case "excel":
                    c5911ly1 = new C5911ly1("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                    break;
                case "powerpoint":
                    c5911ly1 = new C5911ly1("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");
                    break;
                default:
                    c5911ly1 = new C5911ly1("pdf", "application/pdf");
                    break;
            }
            str7 = (String) c5911ly1.O;
            str8 = (String) c5911ly1.P;
            t00 = c6996q12.b;
            if (AbstractC8011tn2.o(str6)) {
                str9 = "document";
            } else {
                str9 = str6;
            }
            t00.getClass();
            hashSet = T00.b;
            synchronized (hashSet) {
                File fileG = t00.g();
                file = new File(fileG, AbstractC6731p13.b(T00.h(str9), str7, new S00(fileG, 1)));
                hashSet.add(file.getAbsolutePath());
            }
            try {
                try {
                    T00 t01 = c6996q12.b;
                    C5670l4 c5670l4 = new C5670l4(c6996q12, str5, str6, c5766lQ3, 7);
                    t01.getClass();
                    T00.l(file, c5670l4);
                    c6996q12.b.getClass();
                    T00.f(file);
                    zI = c6996q12.i(file, str8);
                    String name = file.getName();
                    if (zI) {
                        str10 = " aur khol diya 📄";
                    } else {
                        str10 = ".";
                    }
                    String strJ = AbstractC1258Mc0.j("'", name, "' bana diya", str10);
                    jSONObject = AbstractC0094Ax.r("success", "message", strJ, true);
                    c6996q12 = strJ;
                } catch (Exception e) {
                    String str11 = "Document banane me dikkat: " + e.getMessage();
                    jSONObject = new JSONObject();
                    jSONObject.put("success", false);
                    jSONObject.put("message", str11);
                    T00 t02 = c6996q12.b;
                    t02.getClass();
                    T00.f(file);
                    c6996q12 = t02;
                }
                return jSONObject;
            } catch (Throwable th) {
                c6996q12.b.getClass();
                T00.f(file);
                throw th;
            }
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c5766lQ2 = c5924m10.V;
        C5766lQ1 c5766lQ4 = c5924m10.U;
        str2 = c5924m10.T;
        String str12 = c5924m10.S;
        C6996q10 c6996q13 = c5924m10.R;
        Gg3.i(obj);
        c5766lQ1 = c5766lQ4;
        str = str12;
        objH = obj;
        c6996q11 = c6996q13;
        String str13 = (String) objH;
        if (str13 == null) {
            str13 = "";
        }
        c5766lQ2.O = str13;
        str5 = str;
        str6 = str2;
        c6996q12 = c6996q11;
        c5766lQ3 = c5766lQ1;
        if (AbstractC8011tn2.o((CharSequence) c5766lQ3.O)) {
            return AbstractC0094Ax.r("success", "message", "Document me kya likhun? thoda content ya description do.", false);
        }
        c6996q12.getClass();
        switch (str5) {
            case -934426579:
                if (str5.equals("resume")) {
                    c5911ly1 = new C5911ly1("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
                } else {
                    c5911ly1 = new C5911ly1("pdf", "application/pdf");
                }
                break;
            case 3655434:
                if (str5.equals("word")) {
                    c5911ly1 = new C5911ly1("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");
                } else {
                    c5911ly1 = new C5911ly1("pdf", "application/pdf");
                }
                break;
            case 96948919:
                if (str5.equals("excel")) {
                    c5911ly1 = new C5911ly1("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
                } else {
                    c5911ly1 = new C5911ly1("pdf", "application/pdf");
                }
                break;
            case 456501163:
                if (str5.equals("powerpoint")) {
                    c5911ly1 = new C5911ly1("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation");
                } else {
                    c5911ly1 = new C5911ly1("pdf", "application/pdf");
                }
                break;
            default:
                c5911ly1 = new C5911ly1("pdf", "application/pdf");
                break;
        }
        str7 = (String) c5911ly1.O;
        str8 = (String) c5911ly1.P;
        t00 = c6996q12.b;
        if (AbstractC8011tn2.o(str6)) {
            str9 = "document";
        } else {
            str9 = str6;
        }
        t00.getClass();
        hashSet = T00.b;
        synchronized (hashSet) {
            File fileG2 = t00.g();
            file = new File(fileG2, AbstractC6731p13.b(T00.h(str9), str7, new S00(fileG2, 1)));
            hashSet.add(file.getAbsolutePath());
            T00 t03 = c6996q12.b;
            C5670l4 c5670l5 = new C5670l4(c6996q12, str5, str6, c5766lQ3, 7);
            t03.getClass();
            T00.l(file, c5670l5);
            c6996q12.b.getClass();
            T00.f(file);
            zI = c6996q12.i(file, str8);
            String name2 = file.getName();
            if (zI) {
                str10 = " aur khol diya 📄";
            } else {
                str10 = ".";
            }
            String strJ2 = AbstractC1258Mc0.j("'", name2, "' bana diya", str10);
            jSONObject = AbstractC0094Ax.r("success", "message", strJ2, true);
            c6996q12 = strJ2;
            return jSONObject;
        }
    }

    /* JADX WARN: Code duplicated, block: B:342:0x0802  */
    /* JADX WARN: Code duplicated, block: B:345:0x0820  */
    /* JADX WARN: Code duplicated, block: B:347:0x082e  */
    /* JADX WARN: Code duplicated, block: B:348:0x0833  */
    /* JADX WARN: Code duplicated, block: B:355:0x0862  */
    /* JADX WARN: Code duplicated, block: B:357:0x0870  */
    /* JADX WARN: Code duplicated, block: B:358:0x0875  */
    /* JADX WARN: Code duplicated, block: B:364:0x088e  */
    /* JADX WARN: Code duplicated, block: B:366:0x0899 A[LOOP:3: B:365:0x0897->B:366:0x0899, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:369:0x08ac A[LOOP:4: B:369:0x08ac->B:381:0x08ed, LOOP_START, PHI: r4
  0x08ac: PHI (r4v108 int) = (r4v106 int), (r4v109 int) binds: [B:368:0x08aa, B:381:0x08ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:371:0x08b5 A[LOOP:5: B:371:0x08b5->B:378:0x08e8, LOOP_START, PHI: r8
  0x08b5: PHI (r8v37 int) = (r8v36 int), (r8v38 int) binds: [B:370:0x08b3, B:378:0x08e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:373:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:374:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:378:0x08e8 A[LOOP:5: B:371:0x08b5->B:378:0x08e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:381:0x08ed A[LOOP:4: B:369:0x08ac->B:381:0x08ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:396:0x0940 A[LOOP:7: B:394:0x093a->B:396:0x0940, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:399:0x0953 A[LOOP:8: B:397:0x094c->B:399:0x0953, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:406:0x0975  */
    /* JADX WARN: Code duplicated, block: B:408:0x0978  */
    /* JADX WARN: Code duplicated, block: B:430:0x0982 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:440:0x0840 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:441:0x0836 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:446:0x0882 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:447:0x0879 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:452:0x08ef A[EDGE_INSN: B:452:0x08ef->B:382:0x08ef BREAK  A[LOOP:4: B:369:0x08ac->B:381:0x08ed], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:453:0x08ea A[EDGE_INSN: B:453:0x08ea->B:379:0x08ea BREAK  A[LOOP:5: B:371:0x08b5->B:378:0x08e8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x0919 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:457:0x0915 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:458:0x0931 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:459:0x0928 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x015b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v8, types: [Q50] */
    public static final Object e(C6996q10 c6996q10, File file, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        C6460o10 c6460o10;
        XU xu;
        String str3;
        String strQ;
        String strH;
        String string;
        Object next;
        String str4;
        ?? arrayList;
        Iterator it;
        Iterator it2;
        String strC;
        boolean zEquals;
        String str5;
        String str6;
        String str7;
        String string2;
        boolean z;
        String str8;
        Object nu1;
        String string3;
        ArrayList<String> arrayListW;
        ArrayList<String> arrayListW2;
        int size;
        int[][] iArr;
        int i;
        int size2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        U00 u00;
        int i4;
        int i5;
        int i6;
        int size3;
        int i7;
        int iMax;
        boolean z2;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList4;
        LinkedHashMap linkedHashMap2;
        ArrayList arrayList5;
        Integer num;
        int iIntValue;
        Integer num2;
        int iIntValue2;
        C6996q10 c6996q11 = c6996q10;
        File file2 = file;
        c6996q10.getClass();
        if (interfaceC4174fU instanceof C6460o10) {
            c6460o10 = (C6460o10) interfaceC4174fU;
            int i8 = c6460o10.X;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c6460o10.X = i8 - Integer.MIN_VALUE;
            } else {
                c6460o10 = new C6460o10(c6996q11, interfaceC4174fU);
            }
        } else {
            c6460o10 = new C6460o10(c6996q11, interfaceC4174fU);
        }
        C6460o10 c6460o11 = c6460o10;
        Object obj = c6460o11.V;
        XU xu2 = XU.O;
        int i9 = c6460o11.X;
        if (i9 == 0) {
            Gg3.i(obj);
            int iH = AbstractC8070u13.h(AbstractC3946ed0.i(file));
            int iC = AbstractC0094Ax.C(iH);
            if (iC == 4) {
                return new C2712a10(file.getName(), true);
            }
            if (iC == 5) {
                return new C2712a10(file.getName(), false);
            }
            c6996q11.b.getClass();
            int iH2 = AbstractC8070u13.h(AbstractC3946ed0.i(file));
            int iC2 = AbstractC0094Ax.C(iH2);
            if (iC2 == 0 || iC2 == 1 || iC2 == 2) {
                HashMap map = new HashMap();
                try {
                    try {
                        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(file2), 8192));
                        try {
                            ZipEntry nextEntry = zipInputStream.getNextEntry();
                            while (nextEntry != null) {
                                if (nextEntry.isDirectory()) {
                                    xu = xu2;
                                } else {
                                    String name = nextEntry.getName();
                                    int iC3 = AbstractC0094Ax.C(iH2);
                                    if (iC3 != 0) {
                                        xu = xu2;
                                        zEquals = iC3 == 1 ? name.equals("xl/sharedStrings.xml") || (AbstractC8011tn2.u(name, "xl/worksheets/", false) && AbstractC8011tn2.l(name, ".xml", false)) : iC3 == 2 && AbstractC8011tn2.u(name, "ppt/slides/slide", false) && AbstractC8011tn2.l(name, ".xml", false);
                                    } else {
                                        xu = xu2;
                                        zEquals = name.equals("word/document.xml");
                                    }
                                    if (zEquals) {
                                        try {
                                            map.put(nextEntry.getName(), new String(AbstractC9048xf3.g(zipInputStream), SD.a));
                                        } catch (Throwable th) {
                                            th = th;
                                            Throwable th2 = th;
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                AbstractC8254uh3.a(zipInputStream, th2);
                                                throw th3;
                                            }
                                        }
                                    }
                                }
                                zipInputStream.closeEntry();
                                nextEntry = zipInputStream.getNextEntry();
                                xu2 = xu;
                            }
                            xu = xu2;
                            AbstractC8254uh3.a(zipInputStream, null);
                            int iC4 = AbstractC0094Ax.C(iH2);
                            int i10 = 10;
                            if (iC4 == 0) {
                                String str9 = (String) map.get("word/document.xml");
                                if (str9 != null) {
                                    String strI0 = AbstractC5868ln2.i0(str9, "<w:body", str9);
                                    ArrayList arrayList6 = new ArrayList();
                                    for (String str10 : AbstractC8070u13.e(strI0, "w:p")) {
                                        ArrayList<String> arrayListE = AbstractC8070u13.e(str10, "w:r");
                                        ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(arrayListE, 10));
                                        for (String str11 : arrayListE) {
                                            arrayList7.add(new C5911ly1(str11, AbstractC8070u13.j(str11, "w:t")));
                                        }
                                        String strQ2 = AbstractC6552oM.Q(arrayList7, "", null, null, C5120j10.S, 30);
                                        if (!AbstractC8011tn2.o(strQ2)) {
                                            String str12 = (String) AbstractC6552oM.K(AbstractC8070u13.e(str10, "w:pPr"));
                                            if (str12 == null) {
                                                str12 = "";
                                            }
                                            String str13 = (String) AbstractC6552oM.K(AbstractC8070u13.e(str12, "w:pStyle"));
                                            if (str13 == null) {
                                                str13 = "";
                                            }
                                            String lowerCase = AbstractC8070u13.a(str13, "w:val").toLowerCase(Locale.ROOT);
                                            if (lowerCase.equals("title") || (AbstractC5868ln2.x(str12, "w:val=\"center\"", false) && AbstractC5868ln2.x(str10, "<w:sz w:val=\"40\"", false))) {
                                                strH = AbstractC1329Mu.h("# ", AbstractC5868ln2.s0(strQ2).toString());
                                            } else if (AbstractC8011tn2.u(lowerCase, "heading", false) || AbstractC5868ln2.x(str12, "<w:pBdr", false)) {
                                                strH = AbstractC1329Mu.h("## ", AbstractC5868ln2.s0(strQ2).toString());
                                            } else if (arrayList7.size() >= 2 && AbstractC5868ln2.x((CharSequence) ((C5911ly1) arrayList7.get(0)).O, "<w:b/>", false) && AbstractC8011tn2.l(AbstractC5868ln2.s0((String) ((C5911ly1) arrayList7.get(0)).P).toString(), ":", false)) {
                                                String string4 = AbstractC5868ln2.s0(AbstractC5868ln2.Z(AbstractC5868ln2.s0((String) ((C5911ly1) arrayList7.get(0)).P).toString(), ":")).toString();
                                                strH = AbstractC5868ln2.s0(AbstractC6552oM.Q(AbstractC6552oM.D(arrayList7, 1), "", null, null, C5120j10.R, 30)).toString();
                                                if (string4.length() != 0) {
                                                    strH = NK.g(string4, " : ", strH);
                                                }
                                            } else {
                                                strH = AbstractC8011tn2.u(AbstractC5868ln2.w0(strQ2).toString(), "•", false) ? AbstractC1329Mu.h("- ", AbstractC5868ln2.s0(AbstractC5868ln2.X("•", AbstractC5868ln2.w0(strQ2).toString())).toString()) : AbstractC5868ln2.s0(strQ2).toString();
                                            }
                                            arrayList6.add(strH);
                                        }
                                    }
                                    strQ = AbstractC6552oM.Q(arrayList6, "\n", null, null, null, 62);
                                } else {
                                    strQ = null;
                                }
                            } else if (iC4 == 1) {
                                Set setKeySet = map.keySet();
                                ArrayList arrayList8 = new ArrayList();
                                for (Object obj2 : setKeySet) {
                                    String str14 = (String) obj2;
                                    if (AbstractC8011tn2.u(str14, "xl/worksheets/", false) && AbstractC8011tn2.l(str14, ".xml", false)) {
                                        arrayList8.add(obj2);
                                    }
                                }
                                Iterator it3 = arrayList8.iterator();
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (it3.hasNext()) {
                                        int i11 = AbstractC8070u13.i((String) next);
                                        do {
                                            Object next2 = it3.next();
                                            int i12 = AbstractC8070u13.i((String) next2);
                                            if (i11 > i12) {
                                                next = next2;
                                                i11 = i12;
                                            }
                                        } while (it3.hasNext());
                                    }
                                } else {
                                    next = null;
                                }
                                String str15 = (String) next;
                                if (str15 == null || (str4 = (String) map.get(str15)) == null) {
                                    strQ = null;
                                } else {
                                    String str16 = (String) map.get("xl/sharedStrings.xml");
                                    if (str16 != null) {
                                        ArrayList arrayListE2 = AbstractC8070u13.e(str16, "si");
                                        arrayList = new ArrayList(AbstractC7088qM.r(arrayListE2, 10));
                                        Iterator it4 = arrayListE2.iterator();
                                        while (it4.hasNext()) {
                                            arrayList.add(AbstractC8070u13.j((String) it4.next(), "t"));
                                        }
                                    } else {
                                        arrayList = 0;
                                    }
                                    if (arrayList == 0) {
                                        arrayList = Q50.O;
                                    }
                                    ArrayList arrayList9 = new ArrayList();
                                    Iterator it5 = AbstractC8070u13.e(str4, "row").iterator();
                                    while (it5.hasNext()) {
                                        String str17 = (String) it5.next();
                                        ArrayList arrayList10 = new ArrayList();
                                        Iterator it6 = AbstractC8070u13.e(str17, "c").iterator();
                                        while (it6.hasNext()) {
                                            String str18 = (String) it6.next();
                                            String strA = AbstractC8070u13.a(str18, "r");
                                            int length = strA.length();
                                            int i13 = 0;
                                            int i14 = 0;
                                            boolean z3 = false;
                                            while (true) {
                                                it = it5;
                                                if (i13 >= length) {
                                                    it2 = it6;
                                                    break;
                                                }
                                                char cCharAt = strA.charAt(i13);
                                                it2 = it6;
                                                if ('A' > cCharAt || cCharAt >= '[') {
                                                    break;
                                                }
                                                i14 = (i14 * 26) + (cCharAt - '@');
                                                i13++;
                                                z3 = true;
                                                it6 = it2;
                                                it5 = it;
                                            }
                                            Integer numValueOf = z3 ? Integer.valueOf(i14 - 1) : null;
                                            String strA2 = AbstractC8070u13.a(str18, "t");
                                            if (strA2.equals("inlineStr")) {
                                                strC = AbstractC8070u13.j(str18, "t");
                                            } else if (strA2.equals("s")) {
                                                String str19 = (String) AbstractC6552oM.K(AbstractC8070u13.e(str18, "v"));
                                                if (str19 == null) {
                                                    str19 = "";
                                                }
                                                Integer numJ = AbstractC7743sn2.j(10, AbstractC5868ln2.s0(AbstractC8070u13.g(str19)).toString());
                                                strC = (String) AbstractC6552oM.L(numJ != null ? numJ.intValue() : -1, arrayList);
                                                if (strC == null) {
                                                    strC = "";
                                                }
                                            } else {
                                                String str20 = (String) AbstractC6552oM.K(AbstractC8070u13.e(str18, "v"));
                                                if (str20 == null) {
                                                    str20 = "";
                                                }
                                                strC = AbstractC8070u13.c(AbstractC8070u13.g(str20));
                                            }
                                            if (numValueOf != null) {
                                                while (arrayList10.size() < numValueOf.intValue()) {
                                                    arrayList10.add("");
                                                }
                                            }
                                            arrayList10.add(strC);
                                            it6 = it2;
                                            it5 = it;
                                        }
                                        Iterator it7 = it5;
                                        while ((!arrayList10.isEmpty()) && AbstractC8011tn2.o((CharSequence) AbstractC6552oM.R(arrayList10))) {
                                            NK.k(arrayList10, 1);
                                        }
                                        if (!arrayList10.isEmpty()) {
                                            arrayList9.add(AbstractC6552oM.Q(arrayList10, " | ", null, null, WR.t0, 30));
                                        }
                                        it5 = it7;
                                    }
                                    strQ = AbstractC6552oM.Q(arrayList9, "\n", null, null, null, 62);
                                }
                            } else if (iC4 != 2) {
                                strQ = null;
                            } else {
                                Set setKeySet2 = map.keySet();
                                ArrayList arrayList11 = new ArrayList();
                                for (Object obj3 : setKeySet2) {
                                    String str21 = (String) obj3;
                                    if (AbstractC8011tn2.u(str21, "ppt/slides/slide", false) && AbstractC8011tn2.l(str21, ".xml", false)) {
                                        arrayList11.add(obj3);
                                    }
                                }
                                List listK0 = AbstractC6552oM.k0(arrayList11, new BT(11));
                                if (listK0.isEmpty()) {
                                    strQ = null;
                                } else {
                                    ArrayList arrayList12 = new ArrayList();
                                    Iterator it8 = listK0.iterator();
                                    while (it8.hasNext()) {
                                        String str22 = (String) map.get((String) it8.next());
                                        if (str22 == null) {
                                            str22 = "";
                                        }
                                        ArrayList arrayListE3 = AbstractC8070u13.e(str22, "p:sp");
                                        ArrayList arrayList13 = new ArrayList(AbstractC7088qM.r(arrayListE3, i10));
                                        Iterator it9 = arrayListE3.iterator();
                                        while (it9.hasNext()) {
                                            ArrayList arrayListE4 = AbstractC8070u13.e((String) it9.next(), "a:p");
                                            ArrayList arrayList14 = new ArrayList(AbstractC7088qM.r(arrayListE4, i10));
                                            Iterator it10 = arrayListE4.iterator();
                                            while (it10.hasNext()) {
                                                arrayList14.add(AbstractC5868ln2.s0(AbstractC8070u13.j((String) it10.next(), "a:t")).toString());
                                            }
                                            ArrayList arrayList15 = new ArrayList();
                                            for (Object obj4 : arrayList14) {
                                                if (((String) obj4).length() > 0) {
                                                    arrayList15.add(obj4);
                                                }
                                            }
                                            arrayList13.add(arrayList15);
                                            i10 = 10;
                                        }
                                        ArrayList arrayList16 = new ArrayList();
                                        for (Object obj5 : arrayList13) {
                                            if (!((List) obj5).isEmpty()) {
                                                arrayList16.add(obj5);
                                            }
                                        }
                                        if (!arrayList16.isEmpty()) {
                                            ArrayList arrayList17 = new ArrayList();
                                            arrayList17.add(AbstractC6552oM.I((List) AbstractC6552oM.I(arrayList16)));
                                            Iterator it11 = AbstractC6552oM.D((Iterable) AbstractC6552oM.I(arrayList16), 1).iterator();
                                            while (it11.hasNext()) {
                                                arrayList17.add("- " + ((String) it11.next()));
                                            }
                                            Iterator it12 = AbstractC7088qM.s(AbstractC6552oM.D(arrayList16, 1)).iterator();
                                            while (it12.hasNext()) {
                                                arrayList17.add("- " + AbstractC5868ln2.s0(AbstractC5868ln2.X("•", (String) it12.next())).toString());
                                            }
                                            arrayList12.add(AbstractC6552oM.Q(arrayList17, "\n", null, null, null, 62));
                                        }
                                        i10 = 10;
                                    }
                                    strQ = AbstractC6552oM.Q(arrayList12, "\n---\n", null, null, null, 62);
                                }
                            }
                            str8 = (strQ == null || (string = AbstractC5868ln2.s0(strQ).toString()) == null || string.length() == 0) ? null : string;
                            str3 = str8;
                        } catch (Throwable th4) {
                            th = th4;
                            xu = xu2;
                        }
                    } catch (Exception unused) {
                        xu = xu2;
                        str3 = null;
                    }
                } catch (Exception unused2) {
                    str3 = null;
                }
            } else {
                if (iC2 == 3) {
                    try {
                        nu1 = AbstractC3946ed0.m(file);
                    } catch (Throwable th5) {
                        nu1 = new NU1(th5);
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    String str23 = (String) nu1;
                    if (str23 != null && (string3 = AbstractC5868ln2.s0(str23).toString()) != null) {
                        str8 = string3.length() == 0 ? null : string3;
                        xu = xu2;
                    }
                    str3 = str8;
                }
                xu = xu2;
                str3 = str8;
            }
            if (str3 == null) {
                return new C3515d10(file.getName());
            }
            int iC5 = AbstractC0094Ax.C(iH);
            if (iC5 == 1) {
                str5 = "excel";
            } else if (iC5 == 2) {
                str5 = "powerpoint";
            } else if (iC5 != 3) {
                LQ1 lq1 = R00.a;
                ArrayList arrayListA = R00.a(AbstractC5868ln2.o0(file.getName(), "."));
                if (arrayListA.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it13 = arrayListA.iterator();
                while (true) {
                    if (!it13.hasNext()) {
                        z = false;
                        break;
                    }
                    if (g.contains((String) it13.next())) {
                        z = true;
                        break;
                    }
                }
                str5 = z ? "resume" : "word";
            } else {
                str5 = "text";
            }
            if (!AbstractC8011tn2.o(str2)) {
                str7 = str5;
                string2 = AbstractC5868ln2.s0(str2).toString();
            } else {
                if (AbstractC8011tn2.o(str)) {
                    return new X00(file.getName());
                }
                String name2 = file.getName();
                String string5 = AbstractC5868ln2.s0(AbstractC5868ln2.n0(name2, '.', name2).replace('-', ' ')).toString();
                String string6 = AbstractC5868ln2.s0(str).toString();
                c6460o11.R = c6996q11;
                c6460o11.S = file2;
                c6460o11.T = str3;
                c6460o11.U = str5;
                c6460o11.X = 1;
                Object objN = c6996q11.c.N(str5, string5, str3, string6, c6460o11);
                XU xu3 = xu;
                if (objN == xu3) {
                    return xu3;
                }
                str6 = str3;
                obj = objN;
            }
            arrayListW = C7191qj1.w(str3);
            arrayListW2 = C7191qj1.w(string2);
            if (((long) arrayListW.size()) * ((long) arrayListW2.size()) > 400000) {
                linkedHashMap = new LinkedHashMap(AbstractC3137bb3.o(new C4586h10(arrayListW, 0)));
                arrayList4 = new ArrayList();
                for (String str24 : arrayListW2) {
                    num2 = (Integer) linkedHashMap.get(str24);
                    if (num2 != null) {
                        iIntValue2 = num2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (iIntValue2 > 0) {
                        linkedHashMap.put(str24, Integer.valueOf(iIntValue2 - 1));
                    } else {
                        arrayList4.add(str24);
                    }
                }
                linkedHashMap2 = new LinkedHashMap(AbstractC3137bb3.o(new C4854i10(0, arrayListW2)));
                arrayList5 = new ArrayList();
                for (String str25 : arrayListW) {
                    num = (Integer) linkedHashMap2.get(str25);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (iIntValue > 0) {
                        linkedHashMap2.put(str25, Integer.valueOf(iIntValue - 1));
                    } else {
                        arrayList5.add(str25);
                    }
                }
                u00 = new U00(arrayList4, arrayList5);
            } else {
                size = arrayListW.size() + 1;
                iArr = new int[size][];
                for (i = 0; i < size; i++) {
                    iArr[i] = new int[arrayListW2.size() + 1];
                }
                size2 = arrayListW.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        i6 = size2 - 1;
                        size3 = arrayListW2.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                i7 = size3 - 1;
                                int[] iArr2 = iArr[size2];
                                if (AbstractC2894ag3.b(arrayListW.get(size2), arrayListW2.get(size3))) {
                                    iMax = iArr[size2 + 1][size3 + 1] + 1;
                                } else {
                                    iMax = Math.max(iArr[size2 + 1][size3], iArr[size2][size3 + 1]);
                                }
                                iArr2[size3] = iMax;
                                if (i7 < 0) {
                                    break;
                                }
                                size3 = i7;
                            }
                        }
                        if (i6 < 0) {
                            break;
                        }
                        size2 = i6;
                    }
                }
                arrayList2 = new ArrayList();
                arrayList3 = new ArrayList();
                i2 = 0;
                i3 = 0;
                while (i2 < arrayListW.size() && i3 < arrayListW2.size()) {
                    if (AbstractC2894ag3.b(arrayListW.get(i2), arrayListW2.get(i3))) {
                        i2++;
                        i3++;
                    } else {
                        i4 = i2 + 1;
                        i5 = i3 + 1;
                        if (iArr[i4][i3] >= iArr[i2][i5]) {
                            arrayList3.add(arrayListW.get(i2));
                            i2 = i4;
                        } else {
                            arrayList2.add(arrayListW2.get(i3));
                            i3 = i5;
                        }
                    }
                }
                while (i2 < arrayListW.size()) {
                    arrayList3.add(arrayListW.get(i2));
                    i2++;
                }
                while (i3 < arrayListW2.size()) {
                    arrayList2.add(arrayListW2.get(i3));
                    i3++;
                }
                u00 = new U00(arrayList2, arrayList3);
            }
            if (u00.a.isEmpty() || !u00.b.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                return new C3247c10(file2.getName());
            }
            try {
                T00 t00 = c6996q11.b;
                C5670l4 c5670l4 = new C5670l4(c6996q11, str7, file2, string2, 8);
                t00.getClass();
                T00.l(file2, c5670l4);
                return new W00(file2.getName(), u00, c6996q11.i(file2, h(file2)));
            } catch (Exception e) {
                String name3 = file2.getName();
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                return new C3782e10(name3, message);
            }
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str26 = c6460o11.U;
        String str27 = c6460o11.T;
        File file3 = c6460o11.S;
        C6996q10 c6996q12 = c6460o11.R;
        Gg3.i(obj);
        str5 = str26;
        str6 = str27;
        file2 = file3;
        c6996q11 = c6996q12;
        J00 j00 = (J00) obj;
        if (AbstractC2894ag3.b(j00, H00.b)) {
            return new Z00(file2.getName());
        }
        if (AbstractC2894ag3.b(j00, H00.a)) {
            return new C4050f10(file2.getName());
        }
        if (!(j00 instanceof I00)) {
            throw new C6288nN();
        }
        List listS = AbstractC5868ln2.S(((I00) j00).a);
        ArrayList arrayList18 = new ArrayList();
        for (Object obj6 : listS) {
            if (!AbstractC8011tn2.u(AbstractC5868ln2.s0((String) obj6).toString(), "```", false)) {
                arrayList18.add(obj6);
            }
        }
        String string7 = AbstractC5868ln2.s0(AbstractC6552oM.Q(arrayList18, "\n", null, null, null, 62)).toString();
        if (AbstractC8011tn2.o(string7)) {
            return new C4050f10(file2.getName());
        }
        string2 = string7;
        str7 = str5;
        str3 = str6;
        arrayListW = C7191qj1.w(str3);
        arrayListW2 = C7191qj1.w(string2);
        if (((long) arrayListW.size()) * ((long) arrayListW2.size()) > 400000) {
            linkedHashMap = new LinkedHashMap(AbstractC3137bb3.o(new C4586h10(arrayListW, 0)));
            arrayList4 = new ArrayList();
            while (r6.hasNext()) {
                num2 = (Integer) linkedHashMap.get(str24);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (iIntValue2 > 0) {
                    linkedHashMap.put(str24, Integer.valueOf(iIntValue2 - 1));
                } else {
                    arrayList4.add(str24);
                }
            }
            linkedHashMap2 = new LinkedHashMap(AbstractC3137bb3.o(new C4854i10(0, arrayListW2)));
            arrayList5 = new ArrayList();
            while (r0.hasNext()) {
                num = (Integer) linkedHashMap2.get(str25);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue > 0) {
                    linkedHashMap2.put(str25, Integer.valueOf(iIntValue - 1));
                } else {
                    arrayList5.add(str25);
                }
            }
            u00 = new U00(arrayList4, arrayList5);
        } else {
            size = arrayListW.size() + 1;
            iArr = new int[size][];
            while (i < size) {
                iArr[i] = new int[arrayListW2.size() + 1];
            }
            size2 = arrayListW.size() - 1;
            if (size2 >= 0) {
                while (true) {
                    i6 = size2 - 1;
                    size3 = arrayListW2.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            i7 = size3 - 1;
                            int[] iArr3 = iArr[size2];
                            if (AbstractC2894ag3.b(arrayListW.get(size2), arrayListW2.get(size3))) {
                                iMax = iArr[size2 + 1][size3 + 1] + 1;
                            } else {
                                iMax = Math.max(iArr[size2 + 1][size3], iArr[size2][size3 + 1]);
                            }
                            iArr3[size3] = iMax;
                            if (i7 < 0) {
                                break;
                                break;
                            }
                            size3 = i7;
                        }
                    }
                    if (i6 < 0) {
                        break;
                        break;
                    }
                    size2 = i6;
                }
            }
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            i2 = 0;
            i3 = 0;
            while (i2 < arrayListW.size()) {
                if (AbstractC2894ag3.b(arrayListW.get(i2), arrayListW2.get(i3))) {
                    i2++;
                    i3++;
                } else {
                    i4 = i2 + 1;
                    i5 = i3 + 1;
                    if (iArr[i4][i3] >= iArr[i2][i5]) {
                        arrayList3.add(arrayListW.get(i2));
                        i2 = i4;
                    } else {
                        arrayList2.add(arrayListW2.get(i3));
                        i3 = i5;
                    }
                }
            }
            while (i2 < arrayListW.size()) {
                arrayList3.add(arrayListW.get(i2));
                i2++;
            }
            while (i3 < arrayListW2.size()) {
                arrayList2.add(arrayListW2.get(i3));
                i3++;
            }
            u00 = new U00(arrayList2, arrayList3);
        }
        if (u00.a.isEmpty()) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (z2) {
            return new C3247c10(file2.getName());
        }
        T00 t01 = c6996q11.b;
        C5670l4 c5670l5 = new C5670l4(c6996q11, str7, file2, string2, 8);
        t01.getClass();
        T00.l(file2, c5670l5);
        return new W00(file2.getName(), u00, c6996q11.i(file2, h(file2)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x03ba, code lost:
    
        if ((r12 instanceof defpackage.C1208Lp1) == false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x03bc, code lost:
    
        defpackage.AbstractC2951au1.i("<w:p><w:r><w:t xml:space=\"preserve\">•  ", defpackage.P73.b(((defpackage.C1208Lp1) r12).a), "</w:t></w:r></w:p>", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x03cc, code lost:
    
        if ((r12 instanceof defpackage.C1519Op1) == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x03ce, code lost:
    
        defpackage.AbstractC2951au1.i("<w:p><w:r><w:t xml:space=\"preserve\">", defpackage.P73.b(((defpackage.C1519Op1) r12).a), "</w:t></w:r></w:p>", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x03dc, code lost:
    
        defpackage.P73.k(r11, new defpackage.C5911ly1("[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Override PartName=\"/word/document.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml\"/></Types>"), new defpackage.C5911ly1("_rels/.rels", defpackage.P73.g("word/document.xml")), new defpackage.C5911ly1("word/document.xml", defpackage.AbstractC6079mb1.e("<?xml version=\"1.0\" encoding=\"UTF-8\" standalone=\"yes\"?><w:document xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\"><w:body>", r10.toString(), "<w:sectPr/></w:body></w:document>")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0407, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x031d, code lost:
    
        if (r10.equals("word") == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0338, code lost:
    
        if (r10.equals("resume") == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0358, code lost:
    
        r9 = j(r13, r12);
        r10 = new java.lang.StringBuilder();
        r9 = r9.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0369, code lost:
    
        if (r9.hasNext() == false) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x036b, code lost:
    
        r12 = (defpackage.AbstractC1727Qp1) r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0375, code lost:
    
        if ((r12 instanceof defpackage.C1623Pp1) == false) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0377, code lost:
    
        defpackage.AbstractC2951au1.i("<w:p><w:pPr><w:jc w:val=\"center\"/><w:spacing w:after=\"120\"/></w:pPr><w:r><w:rPr><w:b/><w:sz w:val=\"40\"/></w:rPr><w:t xml:space=\"preserve\">", defpackage.P73.b(((defpackage.C1623Pp1) r12).a), "</w:t></w:r></w:p>", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0387, code lost:
    
        if ((r12 instanceof defpackage.C1311Mp1) == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0389, code lost:
    
        r12 = (defpackage.C1311Mp1) r12;
        r12.getClass();
        defpackage.AbstractC2951au1.i("<w:p><w:pPr><w:spacing w:before=\"160\" w:after=\"60\"/><w:pBdr><w:bottom w:val=\"single\" w:sz=\"6\" w:space=\"1\" w:color=\"888888\"/></w:pBdr></w:pPr><w:r><w:rPr><w:b/><w:sz w:val=\"30\"/></w:rPr><w:t xml:space=\"preserve\">", defpackage.P73.b(r12.a), "</w:t></w:r></w:p>", r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x039c, code lost:
    
        if ((r12 instanceof defpackage.C1415Np1) == false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x039e, code lost:
    
        r12 = (defpackage.C1415Np1) r12;
        r10.append(defpackage.AbstractC6079mb1.f("<w:p><w:r><w:rPr><w:b/></w:rPr><w:t xml:space=\"preserve\">", defpackage.P73.b(r12.a), " :  </w:t></w:r><w:r><w:t xml:space=\"preserve\">", defpackage.P73.b(r12.b), "</w:t></w:r></w:p>"));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void f(defpackage.C6996q10 r9, java.lang.String r10, java.io.File r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 1054
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6996q10.f(q10, java.lang.String, java.io.File, java.lang.String, java.lang.String):void");
    }

    public static JSONObject g(AbstractC4318g10 abstractC4318g10) throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", abstractC4318g10.a(), abstractC4318g10.a);
        String str = abstractC4318g10.b;
        if (str != null && !AbstractC8011tn2.o(str)) {
            jSONObjectR.put("_reason", str);
        }
        return jSONObjectR;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x003f A[RETURN, SYNTHETIC] */
    public static String h(File file) {
        switch (AbstractC3946ed0.i(file).toLowerCase(Locale.ROOT)) {
            case "pdf":
                return "application/pdf";
            case "docx":
                return "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
            case "pptx":
                return "application/vnd.openxmlformats-officedocument.presentationml.presentation";
            case "xlsx":
                return "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
            default:
                return "*/*";
        }
    }

    public static ArrayList j(String str, String str2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        List listS = AbstractC5868ln2.S(str);
        if (!listS.isEmpty()) {
            Iterator it = listS.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (AbstractC8011tn2.u(AbstractC5868ln2.s0((String) it.next()).toString(), "# ", false)) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if ((!AbstractC8011tn2.o(str2)) && !z) {
            arrayList.add(new C1623Pp1(str2));
        }
        Iterator it2 = AbstractC5868ln2.S(str).iterator();
        while (it2.hasNext()) {
            String string = AbstractC5868ln2.s0((String) it2.next()).toString();
            if (string.length() != 0) {
                if (AbstractC8011tn2.u(string, "## ", false)) {
                    arrayList.add(new C1311Mp1(AbstractC5868ln2.s0(AbstractC5868ln2.X("## ", string)).toString()));
                } else if (AbstractC8011tn2.u(string, "# ", false)) {
                    arrayList.add(new C1623Pp1(AbstractC5868ln2.s0(AbstractC5868ln2.X("# ", string)).toString()));
                } else if (AbstractC8011tn2.u(string, "- ", false) || AbstractC8011tn2.u(string, "* ", false)) {
                    arrayList.add(new C1208Lp1(AbstractC5868ln2.s0(AbstractC5868ln2.A(2, string)).toString()));
                } else {
                    C6869pY0 c6869pY0D = f.d(string);
                    if (c6869pY0D != null) {
                        arrayList.add(new C1415Np1(AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0D.a()).get(1)).toString(), AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0D.a()).get(2)).toString()));
                    } else {
                        arrayList.add(new C1519Op1(string));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.d;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C6192n10(str, this, jSONObject, null), interfaceC4174fU);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("create_document"), C7854tC2.a("update_document"), C7854tC2.a("open_document"), C7854tC2.a("list_documents"), C7854tC2.a("read_document"));
    }

    public final boolean i(File file, String str) {
        try {
            Context context = this.a;
            T00 t00 = this.b;
            t00.getClass();
            context.startActivity(new Intent("android.intent.action.VIEW").setDataAndType(t00.j(file), str).addFlags(268435457));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
