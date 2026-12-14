package defpackage;

import android.net.Uri;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONException;

/* JADX INFO: renamed from: zK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9491zK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ HK S;
    public final /* synthetic */ Uri T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9491zK(HK hk, Uri uri, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = hk;
        this.T = uri;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9491zK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9491zK(this.S, this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0218 A[LOOP:4: B:111:0x0212->B:113:0x0218, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x0243  */
    /* JADX WARN: Code duplicated, block: B:147:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:174:0x0255 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x023d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6 A[Catch: all -> 0x00b2, TryCatch #0 {all -> 0x00b2, blocks: (B:18:0x0041, B:20:0x004c, B:24:0x0058, B:26:0x0064, B:28:0x006a, B:31:0x0071, B:32:0x0084, B:34:0x008a, B:40:0x0099, B:43:0x00a4, B:37:0x008f, B:38:0x0093, B:46:0x00b6, B:47:0x00b8), top: B:150:0x0041, outer: #2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String message;
        String str;
        LinkedHashMap linkedHashMap;
        byte[] byteArray;
        HK hk = this.S;
        Gg3.i(obj);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        try {
            InputStream inputStreamOpenInputStream = hk.a.getContentResolver().openInputStream(this.T);
            Throwable th = null;
            try {
                if (inputStreamOpenInputStream == null) {
                    C7347rK c7347rK = new C7347rK("Zip file khul nahi paayi.");
                    AbstractC8254uh3.a(inputStreamOpenInputStream, null);
                    return c7347rK;
                }
                ZipInputStream zipInputStream = new ZipInputStream(inputStreamOpenInputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStreamOpenInputStream : new BufferedInputStream(inputStreamOpenInputStream, 8192));
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    int i = 0;
                    long length = 0;
                    int i2 = 0;
                    int i3 = 0;
                    while (nextEntry != null && linkedHashMap2.size() < 60 && i2 < 4000) {
                        i2++;
                        String name = nextEntry.getName();
                        if (!nextEntry.isDirectory()) {
                            String strF = XJ.f(name);
                            if (strF == null || !XJ.c(strF)) {
                                i3++;
                            } else {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(400000, 65536));
                                byte[] bArr = new byte[16384];
                                int i4 = 0;
                                while (true) {
                                    int i5 = zipInputStream.read(bArr);
                                    if (i5 < 0) {
                                        byteArray = byteArrayOutputStream.toByteArray();
                                        break;
                                    }
                                    i4 += i5;
                                    if (i4 > 400000) {
                                        byteArray = null;
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i5);
                                }
                                if (byteArray == null || ((long) byteArray.length) + length > 1200000) {
                                    i3++;
                                } else {
                                    length += (long) byteArray.length;
                                    linkedHashMap2.put(strF, new String(byteArray, SD.a));
                                }
                            }
                        }
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                        th = null;
                    }
                    AbstractC8254uh3.a(zipInputStream, th);
                    AbstractC8254uh3.a(inputStreamOpenInputStream, th);
                    if (linkedHashMap2.isEmpty()) {
                        return new C7347rK(AbstractC1329Mu.h("Zip me koi padhne layak code file nahi mili", i3 > 0 ? AbstractC1329Mu.g(" (", i3, " file chhod di - binary, bahut badi, ya galat path).") : "."));
                    }
                    String str2 = this.U;
                    String string = AbstractC5868ln2.s0(str2).toString();
                    boolean zO = AbstractC8011tn2.o(string);
                    String str3 = string;
                    if (zO) {
                        str3 = "project";
                    }
                    String strG = XJ.g(str3);
                    C4410gM c4410gM = hk.b;
                    c4410gM.getClass();
                    if (new File(c4410gM.j(strG), "project.json").exists() || c4410gM.d(strG).isDirectory()) {
                        int i6 = 2;
                        while (true) {
                            if (i6 >= 10) {
                                str3 = th;
                                break;
                            }
                            String strK = AbstractC6494o8.k(str3, i6, " ");
                            String strG2 = XJ.g(strK);
                            if (!new File(c4410gM.j(strG2), "project.json").exists() && !c4410gM.d(strG2).isDirectory()) {
                                str3 = strK;
                                break;
                            }
                            i6++;
                        }
                    }
                    if (str3 == 0) {
                        return new C7347rK(NK.h(AbstractC0094Ax.n("'", str2, "' naam ke project pehle se hain (aur '", str2, " 2' se '"), str2, " 9' tak bhi). Koi dusra naam batao — main pehle wale ke upar likh nahi sakti."));
                    }
                    C3064bK c3064bKC = c4410gM.c(str3, "Zip se import kiya hua project.");
                    Set<String> setKeySet = linkedHashMap2.keySet();
                    ArrayList arrayList = new ArrayList();
                    for (String str4 : setKeySet) {
                        Object objL0 = AbstractC5868ln2.l0(str4, '/', str4);
                        if (!(!objL0.equals(str4))) {
                            objL0 = th;
                        }
                        if (objL0 != null) {
                            arrayList.add(objL0);
                        }
                    }
                    Set setT0 = AbstractC6552oM.t0(arrayList);
                    if (setT0.size() == 1) {
                        Set set = setT0;
                        if (!AbstractC8011tn2.o((CharSequence) AbstractC6552oM.H(set))) {
                            String str5 = AbstractC6552oM.H(set) + "/";
                            Set setKeySet2 = linkedHashMap2.keySet();
                            if ((setKeySet2 instanceof Collection) && setKeySet2.isEmpty()) {
                                linkedHashMap = new LinkedHashMap(PU0.f(linkedHashMap2.size()));
                                for (Map.Entry entry : linkedHashMap2.entrySet()) {
                                    linkedHashMap.put(AbstractC5868ln2.X(str5, (String) entry.getKey()), entry.getValue());
                                }
                                linkedHashMap2 = new LinkedHashMap();
                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                    if (XJ.f((String) entry2.getKey()) != null) {
                                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                    }
                                }
                            } else {
                                Iterator it = setKeySet2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        linkedHashMap = new LinkedHashMap(PU0.f(linkedHashMap2.size()));
                                        while (r2.hasNext()) {
                                            linkedHashMap.put(AbstractC5868ln2.X(str5, (String) entry.getKey()), entry.getValue());
                                        }
                                        linkedHashMap2 = new LinkedHashMap();
                                        while (r4.hasNext()) {
                                            if (XJ.f((String) entry2.getKey()) != null) {
                                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                            }
                                        }
                                    } else if (!AbstractC8011tn2.u((String) it.next(), str5, false)) {
                                    }
                                }
                            }
                        }
                    }
                    Iterator it2 = linkedHashMap2.entrySet().iterator();
                    while (true) {
                        boolean zHasNext = it2.hasNext();
                        str = c3064bKC.a;
                        if (!zHasNext) {
                            break;
                        }
                        Map.Entry entry3 = (Map.Entry) it2.next();
                        if (c4410gM.u(str, (String) entry3.getKey(), (String) entry3.getValue())) {
                            i++;
                        } else {
                            i3++;
                        }
                    }
                    if (i == 0) {
                        AbstractC3946ed0.h(c4410gM.d(str));
                        return new C7347rK("Zip khul gayi par ek bhi file save nahi ho payi - storage bhara ho sakta hai.");
                    }
                    List listH = C4410gM.h(c4410gM, str);
                    String strE = XJ.e(listH);
                    if (strE == null) {
                        strE = c3064bKC.e;
                    }
                    c4410gM.r(C3064bK.a(c3064bKC, null, Ih3.f(listH), strE, System.currentTimeMillis(), null, null, null, null, null, null, 8103));
                    return new C7080qK(i, i3, str, c3064bKC.b);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC8254uh3.a(zipInputStream, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC8254uh3.a(inputStreamOpenInputStream, th4);
                    throw th5;
                }
            }
        } catch (Exception e) {
            message = e.getMessage();
            if (message == null) {
                message = "kharab file";
            }
            return new C7347rK("Zip padhi nahi gayi - ".concat(message));
        }
        message = e.getMessage();
        if (message == null) {
            message = "kharab file";
        }
        return new C7347rK("Zip padhi nahi gayi - ".concat(message));
    }
}
