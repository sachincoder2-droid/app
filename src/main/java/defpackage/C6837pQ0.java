package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: renamed from: pQ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6837pQ0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6837pQ0(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6837pQ0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6837pQ0(interfaceC4174fU, this.S, this.T);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019b  */
    /* JADX WARN: Code duplicated, block: B:105:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d2  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object nu1;
        InputStream inputStreamOpenInputStream;
        Object obj2;
        InputStream inputStream;
        String str;
        Throwable th;
        Object obj3;
        String message;
        String strP0;
        String message2;
        String str2;
        int i;
        FileOutputStream fileOutputStream;
        Throwable th2;
        Object nu2;
        File file;
        Gg3.i(obj);
        Context context = this.S;
        File file2 = new File(context.getCacheDir(), "apk");
        file2.mkdirs();
        String str3 = this.T;
        File file3 = new File(file2, AbstractC5868ln2.j0(str3, '/', str3));
        File file4 = new File(file2, AbstractC3708dj.j(file3.getName(), ".part"));
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            for (int i2 = 0; i2 < length; i2++) {
                file = fileArrListFiles[i2];
                if (!AbstractC2894ag3.b(file.getName(), file3.getName())) {
                    try {
                        file.delete();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        File file5 = new File(str3);
        boolean zIsFile = file5.isFile();
        Object wp0 = UP0.a;
        String str4 = "";
        try {
            try {
                try {
                    try {
                        if (!zIsFile || !file5.canRead()) {
                            try {
                                context.getPackageManager().getPackageInfo("com.termux", 0);
                                nu1 = Boolean.TRUE;
                            } catch (Throwable th3) {
                                nu1 = new NU1(th3);
                            }
                            Boolean bool = Boolean.FALSE;
                            boolean z = nu1 instanceof NU1;
                            Object obj4 = nu1;
                            if (z) {
                                obj4 = bool;
                            }
                            if (((Boolean) obj4).booleanValue()) {
                                try {
                                    inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse("content://com.termux.files" + str3));
                                    obj2 = bool;
                                    if (inputStreamOpenInputStream == null) {
                                        return new WP0(2);
                                    }
                                } catch (FileNotFoundException e) {
                                    String message3 = e.getMessage();
                                    String str5 = message3 == null ? "" : message3;
                                    File file6 = AbstractC3806e6.a;
                                    AbstractC3806e6.c("APK install: termux provider ".concat(AbstractC5868ln2.p0(120, str5)));
                                    if (!AbstractC5868ln2.x(str5, "ENOENT", false) && !AbstractC5868ln2.x(str5, "No such file", true)) {
                                        wp0 = new WP0(2);
                                    }
                                } catch (Exception e2) {
                                    File file7 = AbstractC3806e6.a;
                                    String simpleName = e2.getClass().getSimpleName();
                                    String message4 = e2.getMessage();
                                    AbstractC3806e6.c("APK install: termux provider refused (" + simpleName + ": " + (message4 != null ? AbstractC5868ln2.p0(120, message4) : null) + ")");
                                    return new WP0(2);
                                }
                            } else if (file5.exists()) {
                                wp0 = new WP0(1);
                            }
                            return wp0;
                        }
                        if (file5.length() > 314572800) {
                            return new WP0(3);
                        }
                        try {
                            nu2 = new FileInputStream(file5);
                        } catch (Throwable th4) {
                            nu2 = new NU1(th4);
                        }
                        if (nu2 instanceof NU1) {
                            nu2 = null;
                        }
                        inputStreamOpenInputStream = (FileInputStream) nu2;
                        obj2 = file;
                        if (inputStreamOpenInputStream == null) {
                            return new WP0(2);
                        }
                        byte[] bArr = new byte[65536];
                        long j = 0;
                        while (true) {
                            int i3 = inputStream.read(bArr);
                            if (i3 < 0) {
                                AbstractC8254uh3.a(fileOutputStream, null);
                                AbstractC8254uh3.a(inputStream, null);
                                if (j != 0) {
                                    if (!file4.renameTo(file3)) {
                                        file4.delete();
                                        wp0 = new WP0(4);
                                        break;
                                    }
                                    wp0 = new VP0(file3);
                                    break;
                                }
                                file4.delete();
                                break;
                            }
                            str = str4;
                            j += (long) i3;
                            if (j > 314572800) {
                                fileOutputStream.close();
                                file4.delete();
                                WP0 wp1 = new WP0(3);
                                try {
                                    AbstractC8254uh3.a(fileOutputStream, null);
                                    try {
                                        AbstractC8254uh3.a(inputStream, null);
                                        return wp1;
                                    } catch (Exception e3) {
                                        e = e3;
                                        obj3 = null;
                                        try {
                                            file4.delete();
                                        } catch (Throwable unused2) {
                                        }
                                        File file8 = AbstractC3806e6.a;
                                        String simpleName2 = e.getClass().getSimpleName();
                                        message = e.getMessage();
                                        strP0 = obj3;
                                        if (message != null) {
                                            strP0 = AbstractC5868ln2.p0(120, message);
                                        }
                                        AbstractC3806e6.c("APK install: copy failed (" + simpleName2 + ": " + strP0 + ")");
                                        message2 = e.getMessage();
                                        if (message2 == null) {
                                            str2 = str;
                                        } else {
                                            str2 = message2;
                                        }
                                        if (AbstractC5868ln2.x(str2, "ENOSPC", false)) {
                                            i = 4;
                                        } else {
                                            i = 2;
                                        }
                                        return new WP0(i);
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    obj2 = null;
                                    try {
                                        throw th;
                                    } catch (Throwable th6) {
                                        AbstractC8254uh3.a(inputStream, th);
                                        throw th6;
                                    }
                                }
                            }
                            try {
                                fileOutputStream.write(bArr, 0, i3);
                                str4 = str;
                            } catch (Throwable th7) {
                                th2 = th7;
                                obj2 = null;
                            }
                            th2 = th7;
                            obj2 = null;
                            try {
                                throw th2;
                            } catch (Throwable th8) {
                                AbstractC8254uh3.a(fileOutputStream, th2);
                                throw th8;
                            }
                        }
                        return wp0;
                    } catch (Throwable th9) {
                        str = str4;
                        obj2 = null;
                        th2 = th9;
                    }
                } catch (Throwable th10) {
                    th = th10;
                    th = th;
                    obj2 = obj2;
                    throw th;
                }
                fileOutputStream = new FileOutputStream(file4);
            } catch (Throwable th11) {
                th = th11;
                str = "";
                obj2 = null;
            }
        } catch (Exception e4) {
            e = e4;
            obj3 = obj2;
            file4.delete();
            File file9 = AbstractC3806e6.a;
            String simpleName3 = e.getClass().getSimpleName();
            message = e.getMessage();
            strP0 = obj3;
            if (message != null) {
                strP0 = AbstractC5868ln2.p0(120, message);
            }
            AbstractC3806e6.c("APK install: copy failed (" + simpleName3 + ": " + strP0 + ")");
            message2 = e.getMessage();
            if (message2 == null) {
                str2 = str;
            } else {
                str2 = message2;
            }
            if (AbstractC5868ln2.x(str2, "ENOSPC", false)) {
                i = 4;
            } else {
                i = 2;
            }
            return new WP0(i);
        }
        inputStream = inputStreamOpenInputStream;
    }
}
