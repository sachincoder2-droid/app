package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: p50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6748p50 {
    public static final Object j = new Object();
    public static volatile C6748p50 k;
    public final ReentrantReadWriteLock a;
    public final C0346Di b;
    public volatile int c;
    public final Handler d;
    public final C5676l50 e;
    public final InterfaceC6480o50 f;
    public final C0675Gm0 g;
    public final int h;
    public final C6596oX i;

    public C6748p50(C0027Ag0 c0027Ag0) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        InterfaceC6480o50 interfaceC6480o50 = c0027Ag0.a;
        this.f = interfaceC6480o50;
        int i = c0027Ag0.b;
        this.h = i;
        this.i = c0027Ag0.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new C0346Di(0);
        this.g = new C0675Gm0(26);
        C5676l50 c5676l50 = new C5676l50(this);
        this.e = c5676l50;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (b() == 0) {
            try {
                interfaceC6480o50.a(new C5408k50(c5676l50));
            } catch (Throwable th2) {
                e(th2);
            }
        }
    }

    public static C6748p50 a() {
        C6748p50 c6748p50;
        synchronized (j) {
            c6748p50 = k;
            Re3.f("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", c6748p50 != null);
        }
        return c6748p50;
    }

    public static boolean c() {
        return k != null;
    }

    public final int b() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void d() {
        Re3.f("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.h == 1);
        if (b() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            C5676l50 c5676l50 = this.e;
            C6748p50 c6748p50 = c5676l50.a;
            try {
                c6748p50.f.a(new C5408k50(c5676l50));
            } catch (Throwable th) {
                c6748p50.e(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void e(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new RunnableC4299fx(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f() {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new RunnableC4299fx(arrayList, this.c, (Throwable) null));
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    public final CharSequence g(int i, int i2, int i3, CharSequence charSequence) {
        C4657hG2[] c4657hG2Arr;
        Re3.f("Not initialized yet", b() == 1);
        if (i < 0) {
            throw new IllegalArgumentException("start cannot be negative");
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("end cannot be negative");
        }
        Re3.b("start should be <= than end", i <= i2);
        QH2 qh2 = null;
        if (charSequence == null) {
            return null;
        }
        Re3.b("start should be < than charSequence length", i <= charSequence.length());
        Re3.b("end should be < than charSequence length", i2 <= charSequence.length());
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        boolean z = i3 == 1;
        C7398rW2 c7398rW2 = this.e.b;
        c7398rW2.getClass();
        boolean z2 = charSequence instanceof C7995tj2;
        if (z2) {
            ((C7995tj2) charSequence).a();
        }
        if (z2) {
            qh2 = new QH2((Spannable) charSequence);
        } else {
            try {
                if (charSequence instanceof Spannable) {
                    qh2 = new QH2((Spannable) charSequence);
                } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, C4657hG2.class) <= i2) {
                    qh2 = new QH2();
                    qh2.O = false;
                    qh2.P = new SpannableString(charSequence);
                }
            } finally {
                if (z2) {
                    ((C7995tj2) charSequence).b();
                }
            }
        }
        if (qh2 != null && (c4657hG2Arr = (C4657hG2[]) qh2.P.getSpans(i, i2, C4657hG2.class)) != null && c4657hG2Arr.length > 0) {
            for (C4657hG2 c4657hG2 : c4657hG2Arr) {
                int spanStart = qh2.P.getSpanStart(c4657hG2);
                int spanEnd = qh2.P.getSpanEnd(c4657hG2);
                if (spanStart != i2) {
                    qh2.removeSpan(c4657hG2);
                }
                i = Math.min(spanStart, i);
                i2 = Math.max(spanEnd, i2);
            }
        }
        int i4 = i;
        int i5 = i2;
        if (i4 != i5 && i4 < charSequence.length()) {
            QH2 qh3 = (QH2) c7398rW2.I(charSequence, i4, i5, Reader.READ_DONE, z, new YJ1(7, qh2, (C0675Gm0) c7398rW2.P));
            if (qh3 != null) {
                return qh3.P;
            }
            if (!z2) {
                return charSequence;
            }
        } else if (!z2) {
            return charSequence;
        }
        return charSequence;
    }

    public final void h(AbstractC6212n50 abstractC6212n50) {
        Re3.e(abstractC6212n50, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new RunnableC4299fx(Arrays.asList(abstractC6212n50), this.c, (Throwable) null));
            } else {
                this.b.add(abstractC6212n50);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void i(EditorInfo editorInfo) {
        if (b() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        C5676l50 c5676l50 = this.e;
        c5676l50.getClass();
        Bundle bundle = editorInfo.extras;
        C2623Zf1 c2623Zf1 = (C2623Zf1) c5676l50.c.P;
        int iA = c2623Zf1.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) c2623Zf1.R).getInt(iA + c2623Zf1.O) : 0);
        Bundle bundle2 = editorInfo.extras;
        c5676l50.a.getClass();
        bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
