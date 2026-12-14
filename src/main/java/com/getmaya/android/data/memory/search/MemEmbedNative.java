package com.getmaya.android.data.memory.search;

import defpackage.C3208br2;
import defpackage.C5911ly1;
import defpackage.EZ0;
import defpackage.InterfaceC2793aJ0;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087 ¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0087 ¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\bH\u0087 ¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0087 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\bH\u0087 ¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/getmaya/android/data/memory/search/MemEmbedNative;", "", "<init>", "()V", "", "path", "", "threads", "", "nativeOpen", "(Ljava/lang/String;I)J", "handle", "", "ids", "", "nativeEmbed", "(J[I)[F", "nativeDims", "(J)I", "nativeLastError", "()Ljava/lang/String;", "LUG2;", "nativeClose", "(J)V", "onnxruntime", "bridge", "useLibraries", "(Ljava/lang/String;Ljava/lang/String;)V", "Lly1;", "pcPaths", "Lly1;", "", "available$delegate", "LaJ0;", "getAvailable", "()Z", "available", "app_release"}, k = 1, mv = {1, 9, 0})
public final class MemEmbedNative {
    private static volatile C5911ly1 pcPaths;
    public static final MemEmbedNative INSTANCE = new MemEmbedNative();

    /* JADX INFO: renamed from: available$delegate, reason: from kotlin metadata */
    private static final InterfaceC2793aJ0 available = new C3208br2(EZ0.a0);
    public static final int $stable = 8;

    private MemEmbedNative() {
    }

    public static final native void nativeClose(long handle);

    public static final native int nativeDims(long handle);

    public static final native float[] nativeEmbed(long handle, int[] ids);

    public static final native String nativeLastError();

    public static final native long nativeOpen(String path, int threads);

    public final boolean getAvailable() {
        return ((Boolean) available.getValue()).booleanValue();
    }

    public final void useLibraries(String onnxruntime, String bridge) {
        pcPaths = new C5911ly1(onnxruntime, bridge);
    }
}
