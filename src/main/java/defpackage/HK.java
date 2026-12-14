package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class HK {
    public final Context a;
    public final C4410gM b;

    public HK(Context context, C4410gM c4410gM) {
        this.a = context;
        this.b = c4410gM;
    }

    public static final AW2 a(HK hk, AW2 aw2, String str) throws Throwable {
        Uri uriCreateDocument;
        hk.getClass();
        AW2 aw2G = aw2.g(str);
        AW2 aw3 = null;
        if (aw2G != null) {
            if (!"vnd.android.document/directory".equals(AbstractC8606w13.c((Context) aw2G.P, (Uri) aw2G.Q, "mime_type"))) {
                aw2G = null;
            }
            if (aw2G != null) {
                return aw2G;
            }
        }
        Uri uri = (Uri) aw2.Q;
        Context context = (Context) aw2.P;
        try {
            uriCreateDocument = DocumentsContract.createDocument(context.getContentResolver(), uri, "vnd.android.document/directory", str);
        } catch (Exception unused) {
            uriCreateDocument = null;
        }
        if (uriCreateDocument != null) {
            aw3 = new AW2(context, uriCreateDocument, false, 18);
        }
        return aw3;
    }

    public static final String b(HK hk, AbstractC4788hl0 abstractC4788hl0) {
        hk.getClass();
        if (abstractC4788hl0 instanceof C4252fl0) {
            return "internet nahi mil raha.";
        }
        if (!(abstractC4788hl0 instanceof C3984el0)) {
            if (abstractC4788hl0 instanceof C4520gl0) {
                return "theek hai.";
            }
            throw new C6288nN();
        }
        int i = ((C3984el0) abstractC4788hl0).a;
        if (i == 401) {
            return "GitHub token invalid ho gaya hai — Connectors me dobara connect karo.";
        }
        if (i == 422) {
            return "GitHub ne data reject kiya (shayad repo ka naam pehle se use me hai).";
        }
        if (i != 403) {
            return i != 404 ? AbstractC1329Mu.g("GitHub error ", i, ".") : "nahi mila — ya to naam galat hai, ya token ke paas is repo ka access nahi hai.";
        }
        return "GitHub ne mana kar diya (rate limit ya permission).";
    }

    public static final boolean c(HK hk, String str, String str2, File file) {
        OutputStream outputStreamOpenOutputStream;
        ContentResolver contentResolver = hk.a.getContentResolver();
        String strN0 = AbstractC5868ln2.n0(str2, '/', "");
        String strJ0 = AbstractC5868ln2.j0(str2, '/', str2);
        StringBuilder sb = new StringBuilder();
        sb.append(Environment.DIRECTORY_DOCUMENTS);
        sb.append('/');
        sb.append(str);
        if (!AbstractC8011tn2.o(strN0)) {
            sb.append('/');
            sb.append(strN0);
        }
        sb.append('/');
        String string = sb.toString();
        contentResolver.delete(MediaStore.Files.getContentUri("external_primary"), "relative_path=? AND _display_name=?", new String[]{string, strJ0});
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", strJ0);
        contentValues.put("mime_type", e(str2));
        contentValues.put("relative_path", string);
        Uri uriInsert = contentResolver.insert(MediaStore.Files.getContentUri("external_primary"), contentValues);
        if (uriInsert == null || (outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert)) == null) {
            return false;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                AbstractC9048xf3.e(fileInputStream, outputStreamOpenOutputStream);
                AbstractC8254uh3.a(fileInputStream, null);
                AbstractC8254uh3.a(outputStreamOpenOutputStream, null);
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(fileInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC8254uh3.a(outputStreamOpenOutputStream, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x005f A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0087 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x008b A[ORIG_RETURN, RETURN] */
    public static String e(String str) {
        String str2;
        String strA = XJ.a(str);
        switch (strA.hashCode()) {
            case 3401:
                if (strA.equals("js")) {
                    return "text/javascript";
                }
                return "text/plain";
            case 3479:
                str2 = "md";
                strA.equals(str2);
                return "text/plain";
            case 98819:
                if (strA.equals("css")) {
                    return "text/css";
                }
                return "text/plain";
            case 103649:
                if (strA.equals("htm")) {
                    return "text/html";
                }
                return "text/plain";
            case 105441:
                if (strA.equals("jpg")) {
                    return "image/jpeg";
                }
                return "text/plain";
            case 108150:
                if (strA.equals("mjs")) {
                    return "text/javascript";
                }
                return "text/plain";
            case 111145:
                if (strA.equals("png")) {
                    return "image/png";
                }
                return "text/plain";
            case 114276:
                if (strA.equals("svg")) {
                    return "image/svg+xml";
                }
                return "text/plain";
            case 115312:
                str2 = "txt";
                strA.equals(str2);
                return "text/plain";
            case 3213227:
                if (strA.equals("html")) {
                    return "text/html";
                }
                return "text/plain";
            case 3268712:
                if (strA.equals("jpeg")) {
                    return "image/jpeg";
                }
                return "text/plain";
            case 3271912:
                if (strA.equals("json")) {
                    return "application/json";
                }
                return "text/plain";
            default:
                return "text/plain";
        }
    }

    public final Object d(C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        Uri uriD = Ch3.d(this.a);
        return uriD == null ? AbstractC5030if3.h(AbstractC5651l00.b, new C8955xK(this, c3064bK, null), interfaceC4174fU) : AbstractC5030if3.h(AbstractC5651l00.b, new C9223yK(this, c3064bK, uriD, null), interfaceC4174fU);
    }

    public final boolean f(File file) {
        Context context = this.a;
        try {
            Intent intentAddFlags = new Intent("android.intent.action.VIEW").setDataAndType(FileProvider.d(context, context.getPackageName() + ".fileprovider", file), "text/html").addFlags(268435457);
            Intent intent = new Intent(intentAddFlags).setPackage("com.android.chrome");
            if (context.getPackageManager().resolveActivity(intent, 0) != null) {
                context.startActivity(intent);
            } else {
                context.startActivity(intentAddFlags);
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        AK ak;
        HK hk;
        if (interfaceC4174fU instanceof AK) {
            ak = (AK) interfaceC4174fU;
            int i = ak.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                ak.U = i - Integer.MIN_VALUE;
            } else {
                ak = new AK(this, interfaceC4174fU);
            }
        } else {
            ak = new AK(this, interfaceC4174fU);
        }
        Object objH = ak.S;
        XU xu = XU.O;
        int i2 = ak.U;
        if (i2 != 0) {
            if (i2 == 1) {
                hk = ak.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        CK ck = new CK(this, c3064bK, null);
        ak.R = this;
        ak.U = 1;
        objH = AbstractC5030if3.h(executorC8203uX, ck, ak);
        if (objH == xu) {
            return xu;
        }
        hk = this;
        File file = (File) objH;
        if (file == null) {
            return Boolean.FALSE;
        }
        AX ax = AbstractC5651l00.a;
        C6946pp0 c6946pp0 = AbstractC8996xU0.a;
        BK bk = new BK(hk, file, null);
        ak.R = null;
        ak.U = 2;
        objH = AbstractC5030if3.h(c6946pp0, bk, ak);
        return objH == xu ? xu : objH;
    }

    public final boolean h(C3064bK c3064bK, File file, String str) {
        Context context = this.a;
        try {
            Intent intentAddFlags = new Intent("android.intent.action.SEND").setType("application/zip").putExtra("android.intent.extra.STREAM", FileProvider.d(context, context.getPackageName() + ".fileprovider", file)).putExtra("android.intent.extra.SUBJECT", c3064bK.b).addFlags(268435457);
            if (str != null) {
                intentAddFlags.setPackage(str);
            }
            if (str == null) {
                intentAddFlags = Intent.createChooser(intentAddFlags, "Project bhejo").addFlags(268435456);
            }
            context.startActivity(intentAddFlags);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void i(String str, String str2) {
        C8179uR c8179uRI = C8179uR.c.I(this.a);
        c8179uRI.k("github", "commit_name", AbstractC5868ln2.s0(str).toString());
        c8179uRI.k("github", "commit_email", AbstractC5868ln2.s0(str2).toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) {
        EK ek;
        HK hk;
        C3064bK c3064bK2;
        String str;
        if (interfaceC4174fU instanceof EK) {
            ek = (EK) interfaceC4174fU;
            int i = ek.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                ek.W = i - Integer.MIN_VALUE;
            } else {
                ek = new EK(this, interfaceC4174fU);
            }
        } else {
            ek = new EK(this, interfaceC4174fU);
        }
        Object objH = ek.U;
        XU xu = XU.O;
        int i2 = ek.W;
        if (i2 != 0) {
            if (i2 == 1) {
                String str2 = ek.T;
                C3064bK c3064bK3 = ek.S;
                HK hk2 = ek.R;
                Gg3.i(objH);
                str = str2;
                c3064bK2 = c3064bK3;
                hk = hk2;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        GK gk = new GK(this, c3064bK, null);
        ek.R = this;
        ek.S = c3064bK;
        ek.T = null;
        ek.W = 1;
        objH = AbstractC5030if3.h(executorC8203uX, gk, ek);
        if (objH == xu) {
            return xu;
        }
        hk = this;
        c3064bK2 = c3064bK;
        str = null;
        File file = (File) objH;
        if (file == null) {
            return Boolean.FALSE;
        }
        AX ax = AbstractC5651l00.a;
        C6946pp0 c6946pp0 = AbstractC8996xU0.a;
        FK fk = new FK(hk, c3064bK2, file, str, null);
        ek.R = null;
        ek.S = null;
        ek.T = null;
        ek.W = 2;
        objH = AbstractC5030if3.h(c6946pp0, fk, ek);
        return objH == xu ? xu : objH;
    }

    public final File k(C3064bK c3064bK) {
        Object nu1;
        String str = c3064bK.a;
        C4410gM c4410gM = this.b;
        List<String> listH = C4410gM.h(c4410gM, str);
        if (listH.isEmpty()) {
            return null;
        }
        File file = new File(this.a.getCacheDir(), "code");
        file.mkdirs();
        File file2 = new File(file, AbstractC3708dj.j(str, ".zip"));
        if (file2.exists()) {
            file2.delete();
        }
        File fileD = c4410gM.d(str);
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file2), 8192));
            try {
                for (String str2 : listH) {
                    File file3 = new File(fileD, str2);
                    if (file3.isFile()) {
                        zipOutputStream.putNextEntry(new ZipEntry(str + "/" + str2));
                        FileInputStream fileInputStream = new FileInputStream(file3);
                        try {
                            AbstractC9048xf3.e(fileInputStream, zipOutputStream);
                            AbstractC8254uh3.a(fileInputStream, null);
                            zipOutputStream.closeEntry();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC8254uh3.a(fileInputStream, th);
                                throw th2;
                            }
                        }
                    }
                }
                AbstractC8254uh3.a(zipOutputStream, null);
                nu1 = file2;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC8254uh3.a(zipOutputStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            nu1 = new NU1(th5);
        }
        return (File) (nu1 instanceof NU1 ? null : nu1);
    }
}
