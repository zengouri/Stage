<?php

use App\Http\Controllers\ProfileController;
use Illuminate\Support\Facades\Route;

Route::get('/', function () {
    return view('welcome');
});

Route::get('/dashboard', function () {
    return view('dashboard');
})->middleware(['auth', 'verified'])->name('dashboard');

Route::middleware(['auth'])->group(function () {

    Route::get('/dashboard', function () {
        return view('dashboard');
    });

    Route::get('/demande/create', [DemandeController::class, 'create']);
    Route::post('/demande/store', [DemandeController::class, 'store']);
    Route::get('/demande/status', [DemandeController::class, 'status']);
});
require __DIR__.'/auth.php';
