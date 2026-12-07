import { Component, inject, OnInit, signal } from '@angular/core';
import { GameService } from '../game-service';
import { CommonModule } from '@angular/common';
import { GameMin } from '../game-data';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-game-list',
  imports: [CommonModule, RouterLink],
  templateUrl: './game-list.html',
  styleUrl: './game-list.css',
})
export class GameList implements OnInit {
  private service = inject(GameService);
  games = signal<GameMin[]>([]);

  ngOnInit() {
    this.service.findAll().subscribe((data) => this.games.set(data));
  }
}
