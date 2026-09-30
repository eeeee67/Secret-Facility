/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Callback
 *  com.sun.jna.IntegerType
 *  com.sun.jna.Library
 *  com.sun.jna.Pointer
 *  com.sun.jna.Structure
 *  com.sun.jna.Structure$FieldOrder
 *  com.sun.jna.ptr.IntByReference
 *  com.sun.jna.ptr.LongByReference
 *  com.sun.jna.ptr.PointerByReference
 */
package com.lowdragmc.shimmer.renderdoc;

import com.sun.jna.Callback;
import com.sun.jna.IntegerType;
import com.sun.jna.Library;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;

interface RenderdocLibrary
extends Library {
    public int RENDERDOC_GetAPI(int var1, PointerByReference var2);

    public static class uint32_t
    extends IntegerType {
        public uint32_t() {
            this(0);
        }

        public uint32_t(int value) {
            super(4, (long)value, true);
        }
    }

    @Structure.FieldOrder(value={"GetAPIVersion", "SetCaptureOptionU32", "SetCaptureOptionF32", "GetCaptureOptionU32", "GetCaptureOptionF32", "SetFocusToggleKeys", "SetCaptureKeys", "GetOverlayBits", "MaskOverlayBits", "RemoveHooks", "UnloadCrashHandler", "SetCaptureFilePathTemplate", "GetCaptureFilePathTemplate", "GetNumCaptures", "GetCapture", "TriggerCapture", "IsTargetControlConnected", "LaunchReplayUI", "SetActiveWindow", "StartFrameCapture", "IsFrameCapturing", "EndFrameCapture", "TriggerMultiFrameCapture", "SetCaptureFileComments", "DiscardFrameCapture", "ShowReplayUI"})
    public static class RenderdocApi
    extends Structure {
        public pRENDERDOC_GetAPIVersion GetAPIVersion;
        public pRENDERDOC_SetCaptureOptionU32 SetCaptureOptionU32;
        public pRENDERDOC_SetCaptureOptionF32 SetCaptureOptionF32;
        public pRENDERDOC_GetCaptureOptionU32 GetCaptureOptionU32;
        public pRENDERDOC_GetCaptureOptionF32 GetCaptureOptionF32;
        public pRENDERDOC_SetFocusToggleKeys SetFocusToggleKeys;
        public pRENDERDOC_SetCaptureKeys SetCaptureKeys;
        public pRENDERDOC_GetOverlayBits GetOverlayBits;
        public pRENDERDOC_MaskOverlayBits MaskOverlayBits;
        public pRENDERDOC_RemoveHooks RemoveHooks;
        public pRENDERDOC_UnloadCrashHandler UnloadCrashHandler;
        public pRENDERDOC_SetCaptureFilePathTemplate SetCaptureFilePathTemplate;
        public pRENDERDOC_GetCaptureFilePathTemplate GetCaptureFilePathTemplate;
        public pRENDERDOC_GetNumCaptures GetNumCaptures;
        public pRENDERDOC_GetCapture GetCapture;
        public pRENDERDOC_TriggerCapture TriggerCapture;
        public pRENDERDOC_IsTargetControlConnected IsTargetControlConnected;
        public pRENDERDOC_LaunchReplayUI LaunchReplayUI;
        public pRENDERDOC_SetActiveWindow SetActiveWindow;
        public pRENDERDOC_StartFrameCapture StartFrameCapture;
        public pRENDERDOC_IsFrameCapturing IsFrameCapturing;
        public pRENDERDOC_EndFrameCapture EndFrameCapture;
        public pRENDERDOC_TriggerMultiFrameCapture TriggerMultiFrameCapture;
        public pRENDERDOC_SetCaptureFileComments SetCaptureFileComments;
        public pRENDERDOC_DiscardFrameCapture DiscardFrameCapture;
        public pRENDERDOC_ShowReplayUI ShowReplayUI;

        public RenderdocApi(Pointer data) {
            super(data);
            this.read();
        }

        public static interface pRENDERDOC_SetCaptureFileComments
        extends Callback {
            public void call(String var1, String var2);
        }

        public static interface pRENDERDOC_TriggerMultiFrameCapture
        extends Callback {
            public void call(uint32_t var1);
        }

        public static interface pRENDERDOC_DiscardFrameCapture
        extends Callback {
            public void call(Pointer var1, Pointer var2);
        }

        public static interface pRENDERDOC_EndFrameCapture
        extends Callback {
            public void call(Pointer var1, Pointer var2);
        }

        public static interface pRENDERDOC_IsFrameCapturing
        extends Callback {
            public uint32_t call();
        }

        public static interface pRENDERDOC_StartFrameCapture
        extends Callback {
            public void call(Pointer var1, Pointer var2);
        }

        public static interface pRENDERDOC_SetActiveWindow
        extends Callback {
            public void call(Pointer var1, Pointer var2);
        }

        public static interface pRENDERDOC_ShowReplayUI
        extends Callback {
            public uint32_t call();
        }

        public static interface pRENDERDOC_LaunchReplayUI
        extends Callback {
            public uint32_t call(uint32_t var1, String var2);
        }

        public static interface pRENDERDOC_IsTargetControlConnected
        extends Callback {
            public uint32_t call();
        }

        public static interface pRENDERDOC_TriggerCapture
        extends Callback {
            public void call();
        }

        public static interface pRENDERDOC_GetCapture
        extends Callback {
            public uint32_t call(int var1, byte[] var2, IntByReference var3, LongByReference var4);
        }

        public static interface pRENDERDOC_GetNumCaptures
        extends Callback {
            public uint32_t call();
        }

        public static interface pRENDERDOC_GetCaptureFilePathTemplate
        extends Callback {
            public String call();
        }

        public static interface pRENDERDOC_SetCaptureFilePathTemplate
        extends Callback {
            public void call(String var1);
        }

        public static interface pRENDERDOC_UnloadCrashHandler
        extends Callback {
            public void call();
        }

        public static interface pRENDERDOC_RemoveHooks
        extends Callback {
            public void call();
        }

        public static interface pRENDERDOC_MaskOverlayBits
        extends Callback {
            public void call(uint32_t var1, uint32_t var2);
        }

        public static interface pRENDERDOC_GetOverlayBits
        extends Callback {
            public uint32_t call();
        }

        public static interface pRENDERDOC_SetCaptureKeys
        extends Callback {
            public void call(int[] var1, int var2);
        }

        public static interface pRENDERDOC_SetFocusToggleKeys
        extends Callback {
            public void call(Pointer var1, int var2);
        }

        public static interface pRENDERDOC_GetCaptureOptionF32
        extends Callback {
            public float call(int var1);
        }

        public static interface pRENDERDOC_GetCaptureOptionU32
        extends Callback {
            public uint32_t call(int var1);
        }

        public static interface pRENDERDOC_SetCaptureOptionF32
        extends Callback {
            public int call(int var1, float var2);
        }

        public static interface pRENDERDOC_SetCaptureOptionU32
        extends Callback {
            public int call(int var1, uint32_t var2);
        }

        public static interface pRENDERDOC_GetAPIVersion
        extends Callback {
            public void call(IntByReference var1, IntByReference var2, IntByReference var3);
        }
    }
}

