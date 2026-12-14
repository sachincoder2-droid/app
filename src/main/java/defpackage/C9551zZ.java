package defpackage;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: zZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9551zZ {
    public final Executor a;
    public final LL1 b;
    public final byte[] c;
    public final File d;
    public final String e;
    public boolean f = false;
    public FZ[] g;
    public byte[] h;

    public C9551zZ(AssetManager assetManager, Executor executor, LL1 ll1, String str, File file) {
        this.a = executor;
        this.b = ll1;
        this.e = str;
        this.d = file;
        int i = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i <= 34) {
            switch (i) {
                case 26:
                    bArr = AbstractC4346g63.d;
                    break;
                case 27:
                    bArr = AbstractC4346g63.c;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = AbstractC4346g63.b;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = AbstractC4346g63.a;
                    break;
            }
        }
        this.c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.b.getClass();
            }
            return null;
        }
    }

    public final void b(int i, Serializable serializable) {
        this.a.execute(new RunnableC6157mt(this, i, serializable, 6));
    }
}
