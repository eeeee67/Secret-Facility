#include <windows.h>
#include <shellapi.h>
#include <string>

#include "pack_data.h"

static bool WritePack(const std::wstring& path) {
    HANDLE h = CreateFileW(path.c_str(), GENERIC_WRITE, 0, nullptr,
                           CREATE_ALWAYS, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) return false;

    DWORD written = 0;
    bool ok = WriteFile(h, PACK_DATA, PACK_SIZE, &written, nullptr) &&
              written == PACK_SIZE;
    CloseHandle(h);
    return ok;
}

int WINAPI wWinMain(HINSTANCE, HINSTANCE, PWSTR, int) {
    wchar_t userProfile[MAX_PATH] = {};
    DWORD n = GetEnvironmentVariableW(L"USERPROFILE", userProfile, MAX_PATH);

    if (n == 0 || n >= MAX_PATH) {
        MessageBoxW(nullptr, L"Could not find your Windows user profile.",
                    L"Secret Facility Installer", MB_OK | MB_ICONERROR);
        return 1;
    }

    std::wstring downloads = std::wstring(userProfile) + L"\\Downloads";
    std::wstring dir = downloads + L"\\Secret Facility";

    CreateDirectoryW(downloads.c_str(), nullptr);
    CreateDirectoryW(dir.c_str(), nullptr);

    std::wstring packPath = dir + L"\\Secret-Facility-1.0.0.mrpack";

    if (!WritePack(packPath)) {
        MessageBoxW(nullptr,
                    L"Could not write the Secret Facility modpack to your Downloads folder.",
                    L"Secret Facility Installer", MB_OK | MB_ICONERROR);
        return 2;
    }

    HINSTANCE result = ShellExecuteW(
        nullptr, L"open", packPath.c_str(), nullptr, nullptr, SW_SHOWNORMAL);

    if ((INT_PTR)result <= 32) {
        MessageBoxW(
            nullptr,
            L"The modpack was extracted successfully, but Windows could not open it automatically.\n\n"
            L"Open the .mrpack file in Downloads\\Secret Facility with Modrinth App.",
            L"Secret Facility Installer", MB_OK | MB_ICONINFORMATION);
        return 0;
    }

    MessageBoxW(
        nullptr,
        L"Secret Facility has been prepared in Downloads\\Secret Facility.\n\n"
        L"The .mrpack was opened for Modrinth App import.",
        L"Secret Facility Installer", MB_OK | MB_ICONINFORMATION);

    return 0;
}
