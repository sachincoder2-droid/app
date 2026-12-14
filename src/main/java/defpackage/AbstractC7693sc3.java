package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.os.StrictMode;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: sc3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7693sc3 {
    public static final void a(boolean z, InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i, int i2) {
        int i3;
        boolean z2;
        c7639sQ.d0(-361453782);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = i | (c7639sQ.h(z) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= c7639sQ.g(interfaceC0035Ai0) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && c7639sQ.F()) {
            c7639sQ.V();
            z2 = z;
        } else {
            z2 = i4 == 0 ? z : true;
            InterfaceC6123mk1 interfaceC6123mk1O = T03.o(interfaceC0035Ai0, c7639sQ);
            c7639sQ.c0(-971159753);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (objQ == obj) {
                objQ = new C5601ko(interfaceC6123mk1O, z2);
                c7639sQ.l0(objQ);
            }
            C5601ko c5601ko = (C5601ko) objQ;
            c7639sQ.r(false);
            c7639sQ.c0(-971159481);
            boolean zG = c7639sQ.g(c5601ko) | c7639sQ.h(z2);
            Object objQ2 = c7639sQ.Q();
            if (zG || objQ2 == obj) {
                objQ2 = new C5066io(c5601ko, z2);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            A03.j((InterfaceC0035Ai0) objQ2, c7639sQ);
            EQ eq = AbstractC8444vQ0.a;
            c7639sQ.c0(-2068013981);
            InterfaceC0172Bq1 interfaceC0172Bq1 = (InterfaceC0172Bq1) c7639sQ.l(AbstractC8444vQ0.a);
            c7639sQ.c0(1680121597);
            if (interfaceC0172Bq1 == null) {
                interfaceC0172Bq1 = (InterfaceC0172Bq1) Z42.g(Z42.k(Z42.h((View) c7639sQ.l(AndroidCompositionLocals_androidKt.f), C7091qM2.Q), C7091qM2.R));
            }
            c7639sQ.r(false);
            if (interfaceC0172Bq1 == null) {
                Object baseContext = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
                while (true) {
                    if (!(baseContext instanceof ContextWrapper)) {
                        baseContext = null;
                        break;
                    } else if (baseContext instanceof InterfaceC0172Bq1) {
                        break;
                    } else {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    }
                }
                interfaceC0172Bq1 = (InterfaceC0172Bq1) baseContext;
            }
            c7639sQ.r(false);
            if (interfaceC0172Bq1 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner".toString());
            }
            Object objA = interfaceC0172Bq1.a();
            Object obj2 = (InterfaceC6289nN0) c7639sQ.l(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            c7639sQ.c0(-971159120);
            boolean zG2 = c7639sQ.g(objA) | c7639sQ.g(obj2) | c7639sQ.g(c5601ko);
            Object objQ3 = c7639sQ.Q();
            if (zG2 || objQ3 == obj) {
                Object a1 = new A1(objA, obj2, c5601ko, 4, false);
                c7639sQ.l0(a1);
                objQ3 = a1;
            }
            c7639sQ.r(false);
            A03.b(obj2, objA, (InterfaceC0139Bi0) objQ3, c7639sQ);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C5333jo(z2, interfaceC0035Ai0, i, i2, 0);
        }
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static boolean c(File file, Resources resources, int i) throws Throwable {
        InputStream inputStreamOpenRawResource;
        int i2;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i);
            try {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                boolean z = false;
                ?? r1 = 0;
                FileOutputStream fileOutputStream = null;
                try {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                i2 = inputStreamOpenRawResource.read(bArr);
                                if (i2 == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i2);
                            }
                            b(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            z = true;
                            r1 = i2;
                        } catch (IOException e) {
                            e = e;
                            fileOutputStream = fileOutputStream2;
                            e.getMessage();
                            b(fileOutputStream);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            r1 = fileOutputStream;
                        } catch (Throwable th) {
                            th = th;
                            r1 = fileOutputStream2;
                            b(r1);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            throw th;
                        }
                    } catch (IOException e2) {
                        e = e2;
                    }
                    b(inputStreamOpenRawResource);
                    return z;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                b(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStreamOpenRawResource = null;
        }
    }

    public static final boolean d(int i, int i2) {
        return i == i2;
    }

    public static File e(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i = 0; i < 100; i++) {
            File file = new File(cacheDir, str + i);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static MappedByteBuffer f(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException unused) {
            return null;
        }
    }
}
